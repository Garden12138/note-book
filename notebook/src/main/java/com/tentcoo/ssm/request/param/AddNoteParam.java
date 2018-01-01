package com.tentcoo.ssm.request.param;
/**
 * 添加笔记接口参数
 * @author Garden
 * 2018年1月1日
 */
public class AddNoteParam {
	
	private String noteTitle;
	private String noteContent;
	private String isDraft;
	private String userName;
	
	public AddNoteParam() {
		super();
	}
	public AddNoteParam(String noteTitle, String noteContent, String isDraft, String userName) {
		super();
		this.noteTitle = noteTitle;
		this.noteContent = noteContent;
		this.isDraft = isDraft;
		this.userName = userName;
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
	public String getIsDraft() {
		return isDraft;
	}
	public void setIsDraft(String isDraft) {
		this.isDraft = isDraft;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	@Override
	public String toString() {
		return "AddNoteParam [noteTitle=" + noteTitle + ", noteContent=" + noteContent + ", isDraft=" + isDraft
				+ ", userName=" + userName + "]";
	}
}
