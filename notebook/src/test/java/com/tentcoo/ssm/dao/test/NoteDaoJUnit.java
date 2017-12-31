package com.tentcoo.ssm.dao.test;

import static org.junit.Assert.*;

import java.util.Date;
import java.util.List;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.tentcoo.ssm.dao.NoteDao;
import com.tentcoo.ssm.dao.TestDao;
import com.tentcoo.ssm.dao.UserDao;
import com.tentcoo.ssm.entity.NoteEntity;
import com.tentcoo.ssm.entity.TestEntity;
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(value = { "classpath:config/SpringMVC.xml" ,"classpath:config/SpringDatasource.xml"})
public class NoteDaoJUnit {
	
	@Resource
	private NoteDao noteDao;
	@Resource
	private UserDao userDao;
	
	@Test
	public void test() {
		System.out.println("NoteDaoJUnit...");
	}
	
	@Test
	public void addNoteTest(){
		NoteEntity note = new NoteEntity();
		note.setNoteTitle("这是笔记标题...(存在草稿箱中)");
		note.setNoteContent("这是笔记内容...(存在草稿箱中)");
		note.setNoteCreateTime(new Date());
		note.setDraft(false);
		note.setUser(userDao.findUserByName("曾佳达"));
		noteDao.addNote(note);
	}
	
	@Test
	public void findNoteByIdTest(){
		String noteId = "8a8b834e60aca1550160aca15b580000";
		System.out.println(noteDao.findNoteById(noteId));
	}
	
	@Test
	public void findNoteListTest(){
		System.out.println(noteDao.findNoteList(userDao.findUserByName("曾佳达"), true));
	}
	
	@Test
	public void updateNoteTest(){
		NoteEntity note = noteDao.findNoteById("8a8b834e60aca1550160aca15b580000");
		note.setDraft(false);
		noteDao.updateNote(note);
	}
	
}
