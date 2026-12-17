package co.jp.netwisdom.controller;

import java.io.PrintWriter;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import co.jp.netwisdom.entity.Userinfo;
import co.jp.netwisdom.service.inter.UserNameCheckServiceIf;

@Controller
public class UserNameCheckController {
	
	//private UserNameCheckService userNameCheckService= new UserNameCheckService();
	@Autowired
	private UserNameCheckServiceIf userNameCheckService;
	
	@RequestMapping("/userNameCheck")
	public ModelAndView execute(String username, HttpServletResponse response)
			throws Exception {
		
		Userinfo userinfo = userNameCheckService.userNameCheck(username);
		
		PrintWriter pw = response.getWriter();
		//用户名存在
		if(userinfo != null){
			pw.print("1");
		}else{
			pw.print("0");
		}
		
		return null;
	}
}