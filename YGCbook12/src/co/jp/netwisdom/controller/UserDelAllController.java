package co.jp.netwisdom.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import co.jp.netwisdom.service.UserDelAllService;

@Controller
public class UserDelAllController {
	
	//private  UserDelAllService userDelAllService= new UserDelAllService();
	@Autowired
	private  UserDelAllService userDelAllService;
	
	@RequestMapping(value="/delAll")
	public ModelAndView delAll(String[] check)
			throws Exception {

		//UserForm userForm= (UserForm)form;
		//姓名
		String[] usernames = check;
		
		userDelAllService.userDel(usernames);
		
	    ModelAndView mdAndView = new ModelAndView();
	    mdAndView.setViewName("userSearch");
	    return mdAndView;
	}
	

}