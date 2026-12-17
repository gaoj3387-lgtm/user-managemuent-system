package co.jp.netwisdom.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import co.jp.netwisdom.service.inter.UserDelServiceIf;

@Controller
public class UserDelController {
	
	//private UserDelService userDelService= new UserDelService();
	@Autowired
	private UserDelServiceIf userDelService;
	
	@RequestMapping(value="/userDel")
	public ModelAndView userDel(String username)
			throws Exception {

		userDelService.userDel(username);

		ModelAndView mdAndView = new ModelAndView();
	    mdAndView.setViewName("userSearch");
	    return mdAndView;
	}
	

}