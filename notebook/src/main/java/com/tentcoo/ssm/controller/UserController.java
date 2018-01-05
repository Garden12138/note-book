package com.tentcoo.ssm.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.tentcoo.ssm.entity.NoteEntity;
import com.tentcoo.ssm.request.param.AddNoteParam;
import com.tentcoo.ssm.request.param.EditNoteParam;
import com.tentcoo.ssm.request.param.RegisterAndDisplayLoginParam;
import com.tentcoo.ssm.request.param.SecretLoginParam;
import com.tentcoo.ssm.service.NoteService;
import com.tentcoo.ssm.service.UserService;
import com.tentcoo.ssm.utils.JugleRequestParam;

/**
 * 用户控制器
 * @author Garden
 * 2018年1月1日
 */
@Controller
public class UserController {
	
	@Resource
	private UserService userService;
	@Resource
	private NoteService noteService;
	@Resource
	private JugleRequestParam jugleRequestParam;
	
	/**
	 * 用户注册
	 * @param request
	 * @param response
	 * @param param
	 * @return
	 */
	@RequestMapping(produces = "application/json;charset=UTF-8", value = "user/register", method = RequestMethod.POST)
	@ResponseBody
	public Map<Object,Object> register(HttpServletRequest request,HttpServletResponse response
			,@RequestBody RegisterAndDisplayLoginParam param){
		Map<Object,Object> jugleResult = jugleRequestParam.jugleRegisterAndDisplayLogin(param);
		if("error".equals(jugleResult.get("status"))){
			return jugleResult;
		}
		if(!userService.register(param)){
			jugleResult.remove("status");
			jugleResult.put("status", "error");
			jugleResult.put("message", "用户已存在");
			return jugleResult;
		}
		return jugleResult;
	}
	
	/**
	 * 显示登录
	 * @param request
	 * @param response
	 * @param param
	 * @return
	 */
	@RequestMapping(produces = "application/json;charset=UTF-8", value = "user/display_login", method = RequestMethod.POST)
	@ResponseBody
	public Map<Object,Object> displayLogin(HttpServletRequest request,HttpServletResponse response
			,@RequestBody RegisterAndDisplayLoginParam param){
		Map<Object,Object> jugleResult = jugleRequestParam.jugleRegisterAndDisplayLogin(param);
		if("error".equals(jugleResult.get("status"))){
			return jugleResult;
		}
		return userService.displayLogin(param);
	}
	
	/**
	 * 隐示登录
	 * @param request
	 * @param response
	 * @param param
	 * @return
	 */
	@RequestMapping(produces = "application/json;charset=UTF-8", value = "user/secret_login", method = RequestMethod.POST)
	@ResponseBody
	public Map<Object,Object> secretLogin(HttpServletRequest request,HttpServletResponse response
			,@RequestBody SecretLoginParam param){
		Map<Object,Object> jugleResult = jugleRequestParam.jugleSecretLogin(param);
		if("error".equals(jugleResult.get("status"))){
			return jugleResult;
		}
		return userService.secretLogin(param);
	}
	
	/**
	 * 退出
	 * @param request
	 * @param response
	 * @param userName
	 * @return
	 */
	@RequestMapping(produces = "application/json;charset=UTF-8", value = "user/logout", method = RequestMethod.POST)
	@ResponseBody
	public Map<Object,Object> logout(HttpServletRequest request,HttpServletResponse response
			,String userName){
		Map<Object,Object> jugleResult = jugleRequestParam.jugleLogout(userName);
		if("error".equals(jugleResult.get("status"))){
			return jugleResult;
		}
		return userService.logout(userName);
	}
	
	/**
	 * 添加笔记或草稿
	 * @param request
	 * @param response
	 * @param param
	 * @return
	 */
	@RequestMapping(produces = "application/json;charset=UTF-8", value = "user/add_note_or_draft", method = RequestMethod.POST)
	@ResponseBody
	public Map<Object,Object> addNoteOrDraft(HttpServletRequest request,HttpServletResponse response
			,@RequestBody AddNoteParam param){
		Map<Object,Object> jugleResult = jugleRequestParam.jugleAddNoteOrDraft(param);
		if("error".equals(jugleResult.get("status"))){
			return jugleResult;
		}
		return noteService.addNote(param);
	}
	
	/**
	 * 获取笔记或者草稿列表
	 * @param request
	 * @param response
	 * @param userName
	 * @param isDraft
	 * @return
	 */
	@RequestMapping(produces = "application/json;charset=UTF-8", value = "user/get_note_or_draft_list", method = RequestMethod.POST)
	@ResponseBody
	public Map<Object,Object> getNoteOrDraftList(HttpServletRequest request,HttpServletResponse response
			,String userName,String isDraft){
		Map<Object,Object> jugleResult = jugleRequestParam.jugleGetNoteOrDraftList(userName, isDraft);
		if("error".equals(jugleResult.get("status"))){
			return jugleResult;
		}
		List<NoteEntity> noteList = noteService.getNoteList(userName, isDraft);
		jugleResult.put("noteList", noteList);
		return jugleResult;
	}
	
	/**
	 * 编辑笔记或草稿
	 * @param request
	 * @param response
	 * @param param
	 * @return
	 */
	@RequestMapping(produces = "application/json;charset=UTF-8", value = "user/edit_note_or_draft", method = RequestMethod.POST)
	@ResponseBody
	public Map<Object,Object> editNoteOrDraft(HttpServletRequest request,HttpServletResponse response
			,@RequestBody EditNoteParam param){
		Map<Object,Object> jugleResult = jugleRequestParam.jugleEditNoteOrDraft(param);
		if("error".equals(jugleResult.get("status"))){
			return jugleResult;
		}
		return noteService.editNote(param);
	}
	
	@RequestMapping(value = "notebook.html")
	public String getNoteBookPage(){
		return "notebook";
	}
}
