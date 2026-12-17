package co.jp.netwisdom.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.jp.netwisdom.dto.UserRegisterDto;
import co.jp.netwisdom.entity.Hobby;
import co.jp.netwisdom.entity.Userinfo;
import co.jp.netwisdom.mapper.HobbyMapper;
import co.jp.netwisdom.mapper.UserinfoMapper;
import co.jp.netwisdom.service.inter.UserRigsterServiceIf;
import co.jp.netwisdom.utils.MyBatisUtil;

@Service
public class UserRigsterService implements UserRigsterServiceIf{
	
	@Autowired
	HobbyMapper hobbyMapper;
	@Autowired
	UserinfoMapper userinfoMapper;
	
	@Override
	public boolean userRigster(UserRegisterDto dto){
		
		//爱好
		String[] hobbyArray = dto.getHobby();
		List<Hobby> hobbyList = new ArrayList<Hobby>();
		
		if(hobbyArray != null){
			for(int i=0;i<hobbyArray.length;i++){
				Hobby hobbyObject = new Hobby();
				hobbyObject.setUsername(dto.getUsername());
				hobbyObject.setHobby(hobbyArray[i]);
				hobbyList.add(hobbyObject);
			}
		}
		
		boolean successFlag = true;
		
		//插入用户表
		userinfoMapper.save(new Userinfo(dto.getUsername(), dto.getPassword(), dto.getSex() , dto.getMajor(), dto.getIntro()));
		//插入爱好表
		for(Hobby hobby : hobbyList){
			hobbyMapper.save(hobby.getUsername(), hobby.getHobby());
		}
		
		return successFlag;
	}
}
