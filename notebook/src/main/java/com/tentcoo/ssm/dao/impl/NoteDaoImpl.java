package com.tentcoo.ssm.dao.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Repository;

import com.tentcoo.ssm.base.mybatis.UUIDGenerator;
import com.tentcoo.ssm.dao.NoteDao;
import com.tentcoo.ssm.entity.NoteEntity;
import com.tentcoo.ssm.entity.UserEntity;
@Repository
public class NoteDaoImpl implements NoteDao{

	@Resource
	private SqlSessionTemplate sqlSessionTemplate;
	@Resource
	private UUIDGenerator uuidGenerator;
	
	@Override
	public void addNote(NoteEntity note) {
		// TODO Auto-generated method stub
		note.setNoteId(uuidGenerator.generateUUID());
		sqlSessionTemplate.insert("NoteDao.addNote",note);
	}

	@Override
	public NoteEntity findNoteById(String noteId) {
		// TODO Auto-generated method stub
		return sqlSessionTemplate.selectOne("NoteDao.findNoteById", noteId);
	}

	@Override
	public List<NoteEntity> findNoteList(UserEntity user, boolean isDraft) {
		// TODO Auto-generated method stub
		Map paramMap = new HashMap<Object,Object>();
		paramMap.put("user", user);
		paramMap.put("isDraft", isDraft);
		return sqlSessionTemplate.selectList("NoteDao.findNoteList", paramMap);
	}

	@Override
	public void updateNote(NoteEntity note) {
		// TODO Auto-generated method stub
		sqlSessionTemplate.update("NoteDao.updateNote", note);
	}

}
