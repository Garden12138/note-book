package com.tentcoo.ssm.utils;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.tentcoo.ssm.request.param.AddNoteParam;
import com.tentcoo.ssm.request.param.EditNoteParam;
import com.tentcoo.ssm.request.param.RegisterAndDisplayLoginParam;
import com.tentcoo.ssm.request.param.SecretLoginParam;

/**
 * 请求参数判断类
 * @author Garden
 * 2018年1月1日
 */
@Component
public class JugleRequestParam {
	
	/**
	 * 判断注册|显示登录接口参数
	 * @param param
	 * @return
	 */
	public Map<Object,Object> jugleRegisterAndDisplayLogin(RegisterAndDisplayLoginParam param){
		Map<Object,Object> res = new HashMap<Object,Object>();
		if(null == param.getUserName() || "".equals(param.getUserName())){
			res.put("status", "error");
			res.put("message", "用户名为空");
			return res;
		}
		if(null == param.getPassword() || "".equals(param.getPassword())){
			res.put("status", "error");
			res.put("message", "密码为空");
			return res;
		}
		res.put("status", "accept");
		return res;
	}
	
	/**
	 * 判断隐示登录接口参数
	 * @param param
	 * @return
	 */
	public Map<Object,Object> jugleSecretLogin(SecretLoginParam param){
		Map<Object,Object> res = new HashMap<Object,Object>();
		if(null == param.getUserName() || "".equals(param.getUserName())){
			res.put("status", "error");
			res.put("message", "用户名为空");
			return res;
		}
		if(null == param.getPassword() || "".equals(param.getPassword())){
			res.put("status", "error");
			res.put("message", "密码为空");
			return res;
		}
		if(null == param.getToken() || "".equals(param.getToken())){
			res.put("status", "error");
			res.put("message", "token为空");
			return res;
		}
		res.put("status", "accept");
		return res;
	}
	
	/**
	 * 判断退出接口参数
	 * @param userName
	 * @return
	 */
	public Map<Object,Object> jugleLogout(String userName){
		Map<Object,Object> res = new HashMap<Object,Object>();
		if(null == userName || "".equals(userName)){
			res.put("status", "error");
			res.put("message", "用户名为空");
			return res;
		}
		res.put("status", "accept");
		return res;
	}
	
	/**
	 * 判断添加笔记或草稿接口参数
	 * @param param
	 * @return
	 */
	public Map<Object,Object> jugleAddNoteOrDraft(AddNoteParam param){
		Map<Object,Object> res = new HashMap<Object,Object>();
		if(null == param.getNoteTitle() || "".equals(param.getNoteTitle())){
			res.put("status", "error");
			res.put("message", "笔记或草稿标题为空");
			return res;
		}
		if(null == param.getNoteContent() || "".equals(param.getNoteContent())){
			res.put("status", "error");
			res.put("message", "笔记或草稿内容为空");
			return res;
		}
		if(null == param.getIsDraft() || "".equals(param.getIsDraft())){
			res.put("status", "error");
			res.put("message", "笔记或草稿标识为空");
			return res;
		}
		if(null == param.getUserName() || "".equals(param.getUserName())){
			res.put("status", "error");
			res.put("message", "笔记或草稿的用户名为空");
			return res;
		}
		if(!"true".equals(param.getIsDraft()) && !"false".equals(param.getIsDraft())){
			res.put("status", "error");
			res.put("message", "笔记或草稿的标识不是true或者false");
			return res;
		}
		res.put("status", "accept");
		return res;
	}
	
	/**
	 * 判断获取笔记或草稿列表接口参数
	 * @param userName
	 * @param isDraft
	 * @return
	 */
	public Map<Object,Object> jugleGetNoteOrDraftList(String userName,String isDraft){
		Map<Object,Object> res = new HashMap<Object,Object>();
		if(null == userName || "".equals(userName)){
			res.put("status", "error");
			res.put("message", "用户名为空");
			return res;
		}
		if(null == isDraft || "".equals(isDraft)){
			res.put("status", "error");
			res.put("message", "笔记或草稿的标识为空");
			return res;
		}
		if(!"true".equals(isDraft) && !"false".equals(isDraft)){
			res.put("status", "error");
			res.put("message", "笔记或草稿的标识不是true或者false");
			return res;
		}
		res.put("status", "accept");
		return res;
	}
	
	public Map<Object,Object> jugleEditNoteOrDraft(EditNoteParam param){
		Map<Object,Object> res = new HashMap<Object,Object>();
		if(null == param.getNoteId() || "".equals(param.getNoteId())){
			res.put("status", "error");
			res.put("message", "笔记或草稿记录Id为空");
			return res;
		}
		if(null == param.getNoteTitle() || "".equals(param.getNoteTitle())){
			res.put("status", "error");
			res.put("message", "笔记或草稿标题为空");
			return res;
		}
		if(null == param.getNoteContent() || "".equals(param.getNoteContent())){
			res.put("status", "error");
			res.put("message", "笔记或草稿内容为空");
			return res;
		}
		if(null == param.getIsDraft() || "".equals(param.getIsDraft())){
			res.put("status", "error");
			res.put("message", "笔记或草稿标识为空");
			return res;
		}
		if(!"true".equals(param.getIsDraft()) && !"false".equals(param.getIsDraft())){
			res.put("status", "error");
			res.put("message", "笔记或草稿的标识不是true或者false");
			return res;
		}
		res.put("status", "accept");
		return res;
	}
	
}
