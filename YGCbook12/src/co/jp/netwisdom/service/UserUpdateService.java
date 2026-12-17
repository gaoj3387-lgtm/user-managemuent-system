package co.jp.netwisdom.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.jp.netwisdom.dto.UserUpdateDto;
import co.jp.netwisdom.entity.Hobby;
import co.jp.netwisdom.entity.Userinfo;
import co.jp.netwisdom.mapper.HobbyMapper;
import co.jp.netwisdom.mapper.UserinfoMapper;
import co.jp.netwisdom.service.inter.UserUpdateServiceIf;

@Service
public class UserUpdateService implements UserUpdateServiceIf{
	
	@Autowired
	HobbyMapper hobbyMapper;
	@Autowired
	UserinfoMapper userinfoMapper;
	
	public void userUpdate(UserUpdateDto dto){
		
		//姓名
		String username = dto.getUsername();
		//密码
		String password = dto.getPassword();
		//性别
		String sex = dto.getSex();
		//专业
		String major = dto.getMajor();
		//简介
		String intro = dto.getIntro();		
		//爱好
		String[] hobbyArray = dto.getHobby();
		
		List<Hobby> hobbyList = new ArrayList<Hobby>();
		
		if(hobbyArray != null){
			for(int i=0;i<hobbyArray.length;i++){
				Hobby hobbyObject = new Hobby();
				hobbyObject.setUsername(username);
				hobbyObject.setHobby(hobbyArray[i]);
				hobbyList.add(hobbyObject);
			}
		}
		
		//用户信息表論理削除
		userinfoMapper.delUserInfo(username);
		//用户信息表登录
		userinfoMapper.save(new Userinfo(username, password, sex , major, intro));
		//4.发出请求，执行数据库操作
		hobbyMapper.delHobby(username);
		for(Hobby hobby : hobbyList){
			hobbyMapper.save(hobby.getUsername(),hobby.getHobby());
		}
	}
}
