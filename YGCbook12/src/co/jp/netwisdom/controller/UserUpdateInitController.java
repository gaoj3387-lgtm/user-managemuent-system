package co.jp.netwisdom.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import co.jp.netwisdom.dto.HobbyDto;
import co.jp.netwisdom.dto.UserinfoHobbyDto;
import co.jp.netwisdom.service.inter.UserUpdateInitServiceIf;

@Controller
public class UserUpdateInitController{
	
	//private UserUpdateInitService service = new UserUpdateInitService();
	@Autowired
	private UserUpdateInitServiceIf service;
	
	@RequestMapping(value="/userUpdateInit")
	public ModelAndView userUpdateInit(String username)throws Exception {
		
		List<UserinfoHobbyDto>  dtos = service.userUpdateInit(username);
		
		for(UserinfoHobbyDto result: dtos){
			StringBuffer sb = new StringBuffer("");
			for(HobbyDto hobbyDto: result.getHobbyList()){
				if(hobbyDto.getHobby() !=null ){
					sb.append(hobbyDto.getHobby());
				}
			}
			result.setHobbys(sb.toString());
		}
		
		ModelAndView mdAndView = new ModelAndView();
		mdAndView.addObject("dto", dtos.get(0));
		mdAndView.setViewName("userReg");
		return mdAndView;
		
	}
	

}