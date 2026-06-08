package com.kh.web.member.model.service;

import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.web.common.Template;
import com.kh.web.member.model.dao.MemberDao;
import com.kh.web.member.model.dto.MemberDto;
import com.kh.web.member.model.dto.UpdatePwdDto;

public class MemberService {

	private MemberDao md = new MemberDao();
	
	public void validate(MemberDto member) {
		
		
		
	}
	
	public int insertMember(MemberDto member) {
		
		SqlSession sqlsession = Template.getSqlSession();
		
		int result = md.insertMember(sqlsession, member);
		
		if(result>0) {
			sqlsession.commit();
		}
		
		sqlsession.close();
		
		return result;

	}
	
	public MemberDto login(MemberDto member) {
		//로그인 처리 -> DAO로 전달값을 전달해서 SELECT해보기 -> 결과값반환
		//전통적인 session방식 로그인은 조회된 행의 정보를 객체의 필드에 담아서 반환
		//비즈니스 로직~~~
		
		SqlSession sqlsession = Template.getSqlSession();
		
		MemberDto loginMember = md.login(sqlsession, member);
		
		sqlsession.close();
		
		return loginMember;
		
	}
	
	public MemberDto updateMember(Map<String, String> map) {
		
		MemberDto member = null;
		SqlSession sqlsession = Template.getSqlSession();
		
		int result =md.updateMember(sqlsession,map);
		
		if(result > 0) {
			sqlsession.commit();
			member = md.selectMember(sqlsession, Long.parseLong(map.get("userNo")));
		}
		
		sqlsession.close();
		
		return member;
	}
	
	public int updatePassword(UpdatePwdDto upd) {
		
		SqlSession sqlsession = Template.getSqlSession();
		
		int result = md.updatePassword(sqlsession, upd);
		
		if(result > 0) {
			sqlsession.commit();
		}
		sqlsession.close();
		
		return result;
		
	}

	public int deleteMember(MemberDto member) {
		
		SqlSession session = Template.getSqlSession();
		
		int result = md.deleteMember(session, member);
		
		if(result > 0) {
			session.commit();
		}
		
		session.close();
		
		return result;
	}
}
