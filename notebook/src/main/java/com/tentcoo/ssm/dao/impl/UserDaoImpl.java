package com.tentcoo.ssm.dao.impl;
import javax.annotation.Resource;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Repository;
import com.tentcoo.ssm.base.mybatis.UUIDGenerator;
import com.tentcoo.ssm.dao.UserDao;
import com.tentcoo.ssm.entity.UserEntity;
@Repository
public class UserDaoImpl implements UserDao{

	@Resource
	private SqlSessionTemplate sqlSessionTemplate;
	@Resource
	private UUIDGenerator uuidGenerator;
	
	@Override
	public void addUser(UserEntity user) {
		// TODO Auto-generated method stub
		user.setUserId(uuidGenerator.generateUUID());
		sqlSessionTemplate.insert("UserDao.addUser", user);
	}

	@Override
	public UserEntity findUserByName(String userName) {
		// TODO Auto-generated method stub
		return sqlSessionTemplate.selectOne("UserDao.findUserByName", userName);
	}

	@Override
	public UserEntity findUserById(String userId) {
		// TODO Auto-generated method stub
		return sqlSessionTemplate.selectOne("UserDao.findUserById", userId);
	}
	
	@Override
	public void updateUser(UserEntity user) {
		// TODO Auto-generated method stub
		sqlSessionTemplate.update("UserDao.updateUser", user);
	}

}
