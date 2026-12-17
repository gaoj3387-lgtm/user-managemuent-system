package co.jp.netwisdom.service;


import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.jp.netwisdom.entity.Userinfo;
import co.jp.netwisdom.mapper.UserinfoMapper;
import co.jp.netwisdom.service.inter.UserNameCheckServiceIf;
import co.jp.netwisdom.utils.MyBatisUtil;

@Service
public class UserNameCheckService implements UserNameCheckServiceIf{
	
	
	@Autowired
	UserinfoMapper userinfoMapper;
	
	
	@Override
	public Userinfo  userNameCheck(String username){
		
		Userinfo userinfo;
		userinfo = userinfoMapper.checkUserNm(username);
		
		return userinfo;
	}
}
