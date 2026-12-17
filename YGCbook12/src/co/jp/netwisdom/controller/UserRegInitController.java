package co.jp.netwisdom.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class UserRegInitController {

 @RequestMapping("/userRegInit")
 public ModelAndView search() throws Exception {
	 
	  ModelAndView mdAndView = new ModelAndView();
	  mdAndView.setViewName("userReg");
	  return mdAndView;
 }
}