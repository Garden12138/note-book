package com.tentcoo.ssm.service;

import java.util.List;
import java.util.Map;

import com.tentcoo.ssm.entity.NoteEntity;
import com.tentcoo.ssm.request.param.AddNoteParam;
import com.tentcoo.ssm.request.param.EditNoteParam;

/**
 * 笔记服务层接口
 * @author Garden
 * 2017年12月31日
 */
public interface NoteService {
	
	/**
	 * 添加笔记|草稿
	 * @param param
	 */
	public Map<Object,Object> addNote(AddNoteParam param);
	
	/**
	 * 获取笔记|草稿列表
	 * @param isDraft
	 * @param userName
	 * @return
	 */
	public List<NoteEntity> getNoteList(String userName,String isDraft);
	
	/**
	 * 编辑笔记|草稿
	 * @param param
	 * @return
	 */
	public Map<Object,Object> editNote(EditNoteParam param);
}
