package co.jp.netwisdom.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import co.jp.netwisdom.dto.UserUpdateDto;
import co.jp.netwisdom.service.inter.UserUpdateServiceIf;

@Controller
public class UserUpdateController{
	
	//private UserUpdateService userUpdateService = new UserUpdateService();
	@Autowired
	private UserUpdateServiceIf userUpdateService;
	
	@RequestMapping(value="/userUpdate")
	public ModelAndView userUpdate(String username,String password,
			String sex,String major,String intro,String[] hobby)
			throws Exception {

		UserUpdateDto dto = new UserUpdateDto();
		//姓名
		dto.setUsername(username);
		//密码
		dto.setPassword(password);
		//性别
		dto.setSex(sex);
		//专业
		dto.setMajor(major);
		//简介
		dto.setIntro(intro);		
		//简介
		dto.setHobby(hobby);		
		//dto = (UserRegisterDto)BeanPropertiesCopy.copy(userForm,dto)
		
		userUpdateService.userUpdate(dto);
		
	    ModelAndView mdAndView = new ModelAndView();
	    mdAndView.setViewName("userUpdateSuccess");
	    return mdAndView;
	}
	

}