package com.kh.web.board.model.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.kh.web.ajax.model.dto.ReplyDto;
import com.kh.web.board.model.dto.AttachmentDto;
import com.kh.web.board.model.dto.BoardDto;
import com.kh.web.board.model.dto.ImageResponse;
import com.kh.web.common.model.dto.PageInfo;

public class BoardDao {

	public int selectBoardCount(SqlSession sqlsession) {
		return sqlsession.selectOne("boardMapper.selectBoardCount");
	}
	
	public List<BoardDto> selectBoardList(SqlSession sqlsession, PageInfo pi){
		return sqlsession.selectList("boardMapper.selectBoardList",pi);
	}
	
	public int insertBoard(SqlSession sqlsession, BoardDto board) {
		return sqlsession.insert("boardMapper.insertBoard",board);
	}
	
	public int insertAttachment(SqlSession sqlsession, AttachmentDto at) {
		return sqlsession.insert("boardMapper.insertAttachment",at);
	}
	
	public int increaseCount(SqlSession sqlsession,Long boardNo) {
		return sqlsession.update("boardMapper.increaseCount",boardNo);
	}
	
	public BoardDto selectBoard(SqlSession sqlsession, Long boardNo) {
		return sqlsession.selectOne("boardMapper.selectBoard",boardNo);
	}
	
	public AttachmentDto selectAttachment(SqlSession sqlsession, Long boardNo) {
		return sqlsession.selectOne("boardMapper.selectAttachment",boardNo);
	}
	
	public int deleteBoard(SqlSession sqlsession, BoardDto board) {
		return sqlsession.update("boardMapper.deleteBoard",board);
	}
	
	public int deleteAttachment(SqlSession sqlsession, Long boardNo) {
		return sqlsession.delete("boardMapper.deleteAttachment",boardNo);
	}
	
	public int updateBoard(SqlSession sqlsession, BoardDto board) {
		return sqlsession.update("boardMapper.updateBoard",board);
	}
	
	public int updateAttachment(SqlSession sqlsession, AttachmentDto at) {
		return sqlsession.update("boardMapper.updateAttachment",at);
	}
	
	public int insertImage(SqlSession sqlsession, BoardDto board) {
		return sqlsession.insert("boardMapper.insertImage",board);
	}
	
	public List<BoardDto> selectImageList(SqlSession sqlsession){
		return sqlsession.selectList("boardMapper.selectImageList");
	}
	
	public ImageResponse selectImageDetail(SqlSession sqlsession,Long boardNo) {
		return sqlsession.selectOne("boardMapper.selectImageDetail",boardNo);
	}
	
	public int insertReply(SqlSession sqlsession, ReplyDto reply) {
		return sqlsession.insert("boardMapper.insertReply",reply);
	}
	
	public List<ReplyDto> selectReply(SqlSession sqlsession, long boardNo){
		return sqlsession.selectList("boardMapper.selectReply",boardNo);
	}
}
