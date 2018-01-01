package com.tentcoo.ssm.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tentcoo.ssm.dao.NoteDao;
import com.tentcoo.ssm.dao.UserDao;
import com.tentcoo.ssm.entity.NoteEntity;
import com.tentcoo.ssm.entity.UserEntity;
import com.tentcoo.ssm.request.param.AddNoteParam;
import com.tentcoo.ssm.request.param.EditNoteParam;
import com.tentcoo.ssm.service.NoteService;

@Service
public class NoteServiceImpl implements NoteService{

	@Resource
	private UserDao userDao;
	@Resource
	private NoteDao noteDao;
	
	@Override
	@Transactional
	public Map<Object,Object> addNote(AddNoteParam param) {
		// TODO Auto-generated method stub
		Map<Object,Object> res = new HashMap<Object,Object>();
		UserEntity user = userDao.findUserByName(param.getUserName());
		if(null == user){
			res.put("status", "error");
			res.put("message", "添加笔记|草稿失败，用户信息失效，请联系管理员pwq");
			return res;
		}
		NoteEntity note = new NoteEntity();
		note.setNoteTitle(param.getNoteTitle());
		note.setNoteContent(param.getNoteContent());
		note.setUser(user);
		note.setNoteCreateTime(new Date());
		note.setDraft(Boolean.parseBoolean(param.getIsDraft()));
		noteDao.addNote(note);
		res.put("status", "accept");
		return res;
	}

	@Override
	@Transactional
	public List<NoteEntity> getNoteList(String userName,String isDraft) {
		// TODO Auto-generated method stub
		UserEntity user = userDao.findUserByName(userName);
		if(null == user){
			return new ArrayList<NoteEntity>();
		}
		return noteDao.findNoteList(user, Boolean.parseBoolean(isDraft));
	}

	@Override
	@Transactional
	public Map<Object, Object> editNote(EditNoteParam param) {
		// TODO Auto-generated method stub
		Map<Object,Object> res = new HashMap<Object,Object>();
		NoteEntity note = noteDao.findNoteById(param.getNoteId());
		if(null == note){
			res.put("status", "error");
			res.put("message", "编辑笔记|草稿失败，该笔记|草稿不存在，请重新刷新页面");
			return res;
		}
		note.setNoteTitle(param.getNoteTitle());
		note.setNoteContent(param.getNoteContent());
		note.setNoteCreateTime(new Date());
		note.setDraft(Boolean.parseBoolean(param.getIsDraft()));
		noteDao.updateNote(note);
		res.put("status", "accept");
		return res;
	}

}
