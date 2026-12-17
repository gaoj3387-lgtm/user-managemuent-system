package co.jp.netwisdom.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.jp.netwisdom.dto.HobbyDto;
import co.jp.netwisdom.dto.UserinfoHobbyDto;
import co.jp.netwisdom.entity.UserinfoHobby;
import co.jp.netwisdom.mapper.HobbyMapper;
import co.jp.netwisdom.mapper.UserinfoMapper;
import co.jp.netwisdom.service.inter.UserUpdateInitServiceIf;

@Service
public class UserUpdateInitService implements UserUpdateInitServiceIf{
	
	@Autowired
	HobbyMapper hobbyMapper;
	@Autowired
	UserinfoMapper userinfoMapper;
	
	public List<UserinfoHobbyDto> userUpdateInit(String username){
		List<UserinfoHobby> list;
		list = userinfoMapper.findUserInfoAndHobbyByUsername(username);
		System.out.print(list.size());
		
		List<UserinfoHobbyDto> dtos = new ArrayList<UserinfoHobbyDto>();
		
		//标识dto是否被创建
		List<String> userNames = new ArrayList<String>();
		
		System.out.println("用户信息如下:");
		for(UserinfoHobby userinfoHobby:list){
			//当用户名不存在时，证明大的dto未创建
			if(!userNames.contains(userinfoHobby.getUsername())){
				UserinfoHobbyDto dto = new UserinfoHobbyDto(userinfoHobby.getUsername(),
						userinfoHobby.getPassword(), userinfoHobby.getSex(), 
						userinfoHobby.getMajor(), userinfoHobby.getIntro());
				//将创建的大的dto加到画面展示list里去
				dtos.add(dto);
				//将用户名加到用户名list里去
				userNames.add(userinfoHobby.getUsername());
				//将爱好加入子dto中
				if(userinfoHobby.getHobby() != null){
					dto.getHobbyList().add(new HobbyDto(userinfoHobby.getHobby()));
				}
			}else{
				//取得以往添加过的大dto
				for(UserinfoHobbyDto temp: dtos){
					if(temp.getUsername().equals(userinfoHobby.getUsername())){
						//将爱好加入子dto中
						if(userinfoHobby.getHobby() != null){
							temp.getHobbyList().add(new HobbyDto(userinfoHobby.getHobby()));
						}
					}
				}
			}
		}
		return dtos;
	}
}
