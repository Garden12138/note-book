package com.tentcoo.ssm.request.param;
/**
 * 编辑笔记|草稿接口参数
 * @author Garden
 * 2018年1月1日
 */
public class EditNoteParam {
	
	private String noteId;
	private String noteTitle;
	private String noteContent;
	private String isDraft;
	
	public EditNoteParam() {
		super();
	}
	public EditNoteParam(String noteId, String noteTitle, String noteContent, String isDraft) {
		super();
		this.noteId = noteId;
		this.noteTitle = noteTitle;
		this.noteContent = noteContent;
		this.isDraft = isDraft;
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
	public String getIsDraft() {
		return isDraft;
	}
	public void setIsDraft(String isDraft) {
		this.isDraft = isDraft;
	}
	
	@Override
	public String toString() {
		return "EditNoteParam [noteId=" + noteId + ", noteTitle=" + noteTitle + ", noteContent=" + noteContent
				+ ", isDraft=" + isDraft + "]";
	}
}
