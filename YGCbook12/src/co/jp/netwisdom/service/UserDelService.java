package co.jp.netwisdom.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.jp.netwisdom.mapper.HobbyMapper;
import co.jp.netwisdom.mapper.UserinfoMapper;
import co.jp.netwisdom.service.inter.UserDelServiceIf;

@Service
public class UserDelService implements UserDelServiceIf{
	
	@Autowired
	HobbyMapper hobbyMapper;
	@Autowired
	UserinfoMapper userinfoMapper;
	
	@Override
	public void userDel(String username){
		userinfoMapper.delUserInfo(username);
		//用户爱好表論理削除
		//4.发出请求，执行数据库操作
		hobbyMapper.delHobby(username);
        System.out.print("抓到错误了!!!");
	}
}
