package com.tentcoo.ssm.dao.impl;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Resource;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Repository;
import com.tentcoo.ssm.base.mybatis.UUIDGenerator;
import com.tentcoo.ssm.dao.AuthDao;
import com.tentcoo.ssm.entity.AuthEntity;
@Repository
public class AuthDaoImpl implements AuthDao{

	@Resource
	private SqlSessionTemplate sqlSessionTemplate;
	@Resource
	private UUIDGenerator uuidGenerator;
	
	@Override
	public Map<String, String> addAuth(AuthEntity auth) {
		// TODO Auto-generated method stub
		auth.setAuthId(uuidGenerator.generateUUID());
		sqlSessionTemplate.insert("AuthDao.addAuth", auth);
		Map<String, String> res = new HashMap<String,String>();
		res.put("authId", auth.getAuthId());
		res.put("token", auth.getToken());
		return res;
	}

	@Override
	public AuthEntity findAuthByUserId(String userId) {
		// TODO Auto-generated method stub
		return sqlSessionTemplate.selectOne("AuthDao.findAuthByUserId", userId);
	}

	@Override
	public String updateAuth(AuthEntity auth) {
		// TODO Auto-generated method stub
		sqlSessionTemplate.update("AuthDao.updateAuth", auth);
		return auth.getToken();
	}

}
