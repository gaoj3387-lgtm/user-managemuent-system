package co.jp.netwisdom.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import co.jp.netwisdom.dto.HobbyDto;
import co.jp.netwisdom.dto.UserinfoHobbyDto;
import co.jp.netwisdom.service.inter.UserSearchServiceIf;

@Controller
public class UserSearchController{
	
	//private UserSearchService userSearchService = new UserSearchService();
	@Autowired
	private UserSearchServiceIf userSearchService;
	@RequestMapping("/userSearch")
	public ModelAndView userSearch(String username ,String sex,String major)
			throws Exception {
				
		 List<UserinfoHobbyDto> dtos = 
				 userSearchService.userSearch(username,  sex,  major);
		
		for(UserinfoHobbyDto result: dtos){
			System.out.println("--------------------");
			System.out.println("姓名:" + result.getUsername());
			System.out.println("密码:" + result.getPassword());
			System.out.println("性别:" + result.getSex());
			System.out.println("专业:" + result.getMajor());
			System.out.println("简介:" + result.getIntro());
			System.out.print("爱好:");
			StringBuffer sb = new StringBuffer("");
			for(HobbyDto hobbyDto: result.getHobbyList()){
				if(hobbyDto.getHobby() !=null ){
					sb.append(hobbyDto.getHobby() + ",");
				}
			}
			result.setHobbys(sb.toString().replace("0","足球").replace("1","篮球").replace("2","网球"));
			//当有爱好时，才执行截取逗号操作，否则报错
			if(!"".equals(result.getHobbys())){
				if(",".equals(result.getHobbys().substring(result.getHobbys().length()-1))){
					//System.out.print(result.getHobbys().substring(0,sb.toString().length()-1));
					result.setHobbys(result.getHobbys().substring(0,result.getHobbys().length()-1));
				}else{
					//System.out.print(result.getHobbys());
					result.setHobbys(result.getHobbys());
				}
			}
			System.out.println("");
		}
		
	    ModelAndView mdAndView = new ModelAndView();
	    mdAndView.addObject("dtos",dtos);
	    
	    mdAndView.setViewName("userSearch");
	    return mdAndView;
	}
}