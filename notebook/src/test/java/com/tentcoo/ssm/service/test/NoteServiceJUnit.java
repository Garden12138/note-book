package com.tentcoo.ssm.service.test;

import static org.junit.Assert.*;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.tentcoo.ssm.request.param.AddNoteParam;
import com.tentcoo.ssm.request.param.EditNoteParam;
import com.tentcoo.ssm.service.NoteService;
import com.tentcoo.ssm.service.TestService;
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(value = { "classpath:config/SpringMVC.xml" ,"classpath:config/SpringDatasource.xml"})
public class NoteServiceJUnit {

	@Resource
	private NoteService noteService;
	
	@Test
	public void test() {
		System.out.println("NoteServiceJUnit...");
	}
	
	@Test
	public void addNoteTest(){
		AddNoteParam param = new AddNoteParam();
		param.setNoteTitle("这是一个笔记标题，保存在草稿箱中");
		param.setNoteContent("这是一个笔记内容，保存在草稿箱中");
		param.setIsDraft("true");
		param.setUserName("曾佳");
		System.out.println(noteService.addNote(param));
	}
	
	@Test
	public void getNoteListTest(){
		System.out.println(noteService.getNoteList("曾佳", "false"));
	}
	
	@Test
	public void editNoteTest(){
		EditNoteParam param = new EditNoteParam();
		param.setNoteId("4028978760af8ea10160af8ea5640000");
		param.setNoteTitle("这是一个笔记标题，保存在草稿箱中(1)");
		param.setNoteContent("这是一个笔记内容，保存在草稿箱中(1)");
		param.setIsDraft("true");
		noteService.editNote(param);
	}
}
