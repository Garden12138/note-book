package com.tentcoo.ssm.entity;

import java.util.Date;

import org.apache.ibatis.type.Alias;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

/**
 * 笔记实体
 * @author Garden
 * 2017年12月29日
 */
@Alias("NoteEntity")
@JsonIgnoreProperties(value = {"handler"})
public class NoteEntity {
	
	private String noteId;
	private String noteTitle;
	private String noteContent;
	private Date noteCreateTime;
	private boolean isDraft;
	@JsonIgnore
	private UserEntity user;
	public NoteEntity() {
		super();
	}
	public NoteEntity(String noteId, String noteTitle, String noteContent, Date noteCreateTime, boolean isDraft,
			UserEntity user) {
		super();
		this.noteId = noteId;
		this.noteTitle = noteTitle;
		this.noteContent = noteContent;
		this.noteCreateTime = noteCreateTime;
		this.isDraft = isDraft;
		this.user = user;
	}
	public String getNoteId() {
		return noteId;
	}
	public void setNoteId(String noteId) {
		this.noteId = noteId;
	}
	public String getNoteTitle() {
		return noteTitle;
	}
	public void setNoteTitle(String noteTitle) {
		this.noteTitle = noteTitle;
	}
	public String getNoteContent() {
		return noteContent;
	}
	public void setNoteContent(String noteContent) {
		this.noteContent = noteContent;
	}
	public Date getNoteCreateTime() {
		return noteCreateTime;
	}
	public void setNoteCreateTime(Date noteCreateTime) {
		this.noteCreateTime = noteCreateTime;
	}
	public boolean isDraft() {
		return isDraft;
	}
	public void setDraft(boolean isDraft) {
		this.isDraft = isDraft;
	}
	public UserEntity getUser() {
		return user;
	}
	public void setUser(UserEntity user) {
		this.user = user;
	}
	@Override
	public String toString() {
		return "NoteEntity [noteId=" + noteId + ", noteTitle=" + noteTitle + ", noteContent=" + noteContent
				+ ", noteCreateTime=" + noteCreateTime + ", isDraft=" + isDraft + ", user=" + user + "]";
	}
}
