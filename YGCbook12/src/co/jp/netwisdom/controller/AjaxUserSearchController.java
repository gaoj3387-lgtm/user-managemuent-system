package co.jp.netwisdom.controller;

import java.io.PrintWriter;

import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import co.jp.netwisdom.service.inter.AjaxUserSearchServiceIf;

@Controller
public class AjaxUserSearchController{
	
	@Autowired
	private AjaxUserSearchServiceIf ajaxUserSearchService;
	
	@RequestMapping("/searchUsers")
	public ModelAndView execute(String username,String sex, String major,
				HttpServletResponse response)
			throws Exception {
		
		response.setContentType("text/html;charset=utf-8");
		
		PrintWriter out=response.getWriter();
		//把检索结果转换为json序列
		JSONArray json=JSONArray.fromObject(
				ajaxUserSearchService.ajaxUserSearch(username,sex,major));
		JSONObject jo=new JSONObject();
		jo.put("datas", json);
		out.print(jo);
		out.close();
		
		return null;
	}


}