package co.jp.netwisdom.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.jp.netwisdom.mapper.HobbyMapper;
import co.jp.netwisdom.mapper.UserinfoMapper;
import co.jp.netwisdom.service.inter.UserDelAllServiceIf;


@Service
public class UserDelAllService implements UserDelAllServiceIf{
	
	@Autowired
	HobbyMapper hobbyMapper;
	@Autowired
	UserinfoMapper userinfoMapper;
	
	@Override
	public void userDel(String[] usernames){
		
		for(String username : usernames){
			userinfoMapper.delUserInfo(username);
			hobbyMapper.delHobby(username);
		}
	}
}
