package com.kh.web.member.model.dao;

import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.web.member.model.dto.MemberDto;
import com.kh.web.member.model.dto.UpdatePwdDto;

public class MemberDao {

	public int insertMember(SqlSession sqlsession, MemberDto member) {
		return sqlsession.insert("memberMapper.insertMember",member);
	}
	
	public MemberDto login(SqlSession sqlsession, MemberDto member) {
		return sqlsession.selectOne("memberMapper.login",member);
	}
	
	public int updateMember(SqlSession sqlsession,Map<String, String> map) {
		return sqlsession.update("memberMapper.updateMember",map);
	}
	
	public MemberDto selectMember(SqlSession sqlsession, Long userNo) {
		return sqlsession.selectOne("memberMapper.selectMember",userNo);
	}
	
	public int updatePassword(SqlSession sqlsession, UpdatePwdDto upd) {
		return sqlsession.update("memberMapper.updatePassword",upd);
	}

	public int deleteMember(SqlSession session, MemberDto member) {
		return session.update("memberMapper.deleteMember",member);
	}
	
}
