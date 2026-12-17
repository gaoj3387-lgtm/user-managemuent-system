package co.jp.netwisdom.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import co.jp.netwisdom.dto.UserRegisterDto;
import co.jp.netwisdom.service.inter.UserRigsterServiceIf;

@Controller
public class UserRigsterController{
	
	@Autowired
	private UserRigsterServiceIf userRigsterService;
	@RequestMapping(value="/userRegister")
	public ModelAndView userRigster(String username,String password,
			String sex,String major,String intro,String[] hobby)
			throws Exception {

		//UserForm userForm= (UserForm)form;
		
		UserRegisterDto dto = new UserRegisterDto();
		//姓名
		dto.setUsername(username);
		//密码
		dto.setPassword(password);
		//性别
		dto.setSex(sex);
		//专业
		dto.setMajor(sex);
		//简介
		dto.setIntro(intro);		
		//简介
		dto.setHobby(hobby);		
		//dto = (UserRegisterDto)BeanPropertiesCopy.copy(userForm,dto);
		
		boolean successFlag = userRigsterService.userRigster(dto);
		
		//request.setAttribute("admin", admin);
		
	    ModelAndView mdAndView = new ModelAndView();
		if(successFlag){
			mdAndView.setViewName("userRegSuccess");
		}else{
			mdAndView.setViewName("userRegErr");
		}
		return mdAndView;
	}
	
}