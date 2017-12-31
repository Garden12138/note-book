package com.tentcoo.ssm.dao;

import java.util.List;

import com.tentcoo.ssm.entity.NoteEntity;
import com.tentcoo.ssm.entity.UserEntity;

/**
 * 笔记表数据操作层接口
 * @author Garden
 * 2017年12月31日
 */
public interface NoteDao {
	
	public void addNote(NoteEntity note);
	public NoteEntity findNoteById(String noteId);
	public List<NoteEntity> findNoteList(UserEntity user,boolean isDraft);
	public void updateNote(NoteEntity note);
}
