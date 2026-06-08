package com.kh.web.board.model.service;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.kh.web.ajax.model.dto.ReplyDto;
import com.kh.web.board.model.dao.BoardDao;
import com.kh.web.board.model.dto.AttachmentDto;
import com.kh.web.board.model.dto.BoardDto;
import com.kh.web.board.model.dto.BoardResponse;
import com.kh.web.board.model.dto.ImageResponse;
import com.kh.web.common.Template;
import com.kh.web.common.model.dto.PageInfo;

public class BoardService {

		private BoardDao bd = new BoardDao();
		public int selectBoardCount() {
			SqlSession sqlsession = Template.getSqlSession();
			
			int listCount = bd.selectBoardCount(sqlsession);
			
			sqlsession.close();
			
			return listCount;
		}
		
		public List<BoardDto> selectBoardList(PageInfo pi){
			SqlSession sqlsession = Template.getSqlSession();
			
			List<BoardDto> boards = bd.selectBoardList(sqlsession, pi);
			
			sqlsession.close();
			
			return boards;
		}
		
		public int insertBoard(BoardDto board,AttachmentDto at) {
			
			SqlSession sqlsession = Template.getSqlSession();
			
			String newTitle = board.getBoardTitle().replaceAll("<","&lt;");
			board.setBoardTitle(newTitle);
			//INSERT를 두 번
			//BOARD테이블에 한번 => 무조건
			int result = bd.insertBoard(sqlsession, board);
			int atResult = 1;
			//ATTACHMENT테이블에 한번 => 파일이 존재할때만
			if(at != null) {
				at.setRefBno(board.getBoardNo());
				atResult = bd.insertAttachment(sqlsession, at);	
			}
			
			//트랜잭션 처리 => 두개의 DML구문을 하나의 트랜잭션으로 묶어서 처리
			if(result * atResult > 0) {
				sqlsession.commit();
			}else {
				sqlsession.rollback();
			}
			
			sqlsession.close();
			
			return (result*atResult);
		}
		
		public BoardResponse selectBoard(Long boardNo) {
			
			SqlSession sqlsession = Template.getSqlSession();
			
			//총 DB에 세번 가야함
			//UPDATE => 조회수를 증가시키고 =>COMMIT
			//SELECT => BOARD
			//SELECT => ATTACHMENT
			
			int result = bd.increaseCount(sqlsession, boardNo);
			BoardResponse br = null;
			if(result > 0) {
				sqlsession.commit();
				BoardDto board = bd.selectBoard(sqlsession,boardNo);
				AttachmentDto attachment = bd.selectAttachment(sqlsession,boardNo);
				br = new BoardResponse();
				br.setBoard(board);
				br.setAttachment(attachment);
				
			}
			sqlsession.close();
			return br;
		}
		public int deleteBoard(BoardDto board) {
			
			SqlSession sqlsession = Template.getSqlSession();
			
			//삭제요청을 보낸 사용자가 로그인도 안하고 했네? -> SERVLET에서 컷
			//삭제요청을 보낸 사용자가 BOARD의 작성자랑 다르네? => 요청보낸 사용자의 유저NO가 게시글의 작성자 유저NO랑 동일한가?
			BoardDto boardResult = bd.selectBoard(sqlsession,board.getBoardNo());
			
			if(boardResult.getUserNo().longValue() != board.getUserNo().longValue()) {
				return 0;
			}
			//1. BOARD한행 STATUS를 Y로 UPDATE해야겠구나
			int result = bd.deleteBoard(sqlsession,board);
			
			AttachmentDto attachment = bd.selectAttachment(sqlsession, board.getBoardNo());
			
			if(attachment != null) {
				result *= bd.deleteAttachment(sqlsession, board.getBoardNo());
			}
			
			if(result > 0) {
				sqlsession.commit();
			}else {
				sqlsession.rollback();
			}
			
			return result;
		
		}
		
		public int updateBoard(BoardDto board, AttachmentDto at) {
			SqlSession sqlsession = Template.getSqlSession();
			
			//1. WEB_BOARD => UPDATE
			//-----------------------
			
			int result = bd.updateBoard(sqlsession, board);
			
			// 새 첨부피일이 존재할 경우
			if(at != null) {
				if(at.getFileNo() != null) {
					//기존 첨부파일이 존재한다
					result *= bd.updateAttachment(sqlsession, at);
					
				}else {
					//기존 첨부파일이 존재하지않는다
					result *= bd.insertAttachment(sqlsession, at);
				}
			}
			if(result > 0) {
				sqlsession.commit();
			}else {
				sqlsession.rollback();
			}
			sqlsession.close();
			
			return result;
		}
		
		public int insertImage(BoardDto board, List<AttachmentDto> files) {
			
			SqlSession sqlsession = Template.getSqlSession();
			int result = 0;
			
			try {
			// 1번 board를 전달
			 result = bd.insertImage(sqlsession,board);
			
			//2번 Attachment
			if(result > 0) {
				
				for(AttachmentDto file : files) {
					file.setRefBno(board.getBoardNo());
					
					result *= bd.insertAttachment(sqlsession, file);
					if(result == 0) {
						new RuntimeException();
					}
				}
			}
			}catch(Exception e) {
				sqlsession.rollback();
				e.printStackTrace();
				result = 0;
			}finally {
				//3번 전부 다 성공 했으면 커밋
				if(result > 0) {
					sqlsession.commit();
				}else {
					sqlsession.rollback();
				}
				sqlsession.close();
			}
			return result;
			
		}
		
		public List<BoardDto> selectImageList(){
			
			SqlSession sqlsession = Template.getSqlSession();
			
			List<BoardDto> list = bd.selectImageList(sqlsession);
			
			sqlsession.close();
			return list;
			
		}
		
		
		
		public ImageResponse selectImageDetail(Long boardNo) {
			
			SqlSession sqlsession = Template.getSqlSession();
			
			ImageResponse ir = bd.selectImageDetail(sqlsession, boardNo);
			
			sqlsession.close();
			return ir;
		}
		
		public int insertReply(ReplyDto reply) {
			
			SqlSession sqlsession = Template.getSqlSession();
			
			int result = bd.insertReply(sqlsession, reply);
			
			if(result > 0) {
				sqlsession.commit();
			}
			sqlsession.close();
			
			return result;
		}
		
		public List<ReplyDto> selectReply(Long boardNo){
			SqlSession sqlsession = Template.getSqlSession();
			
			List<ReplyDto> reply = bd.selectReply(sqlsession, boardNo);
			
			sqlsession.close();
			return reply;
			
		}
		
		
}
