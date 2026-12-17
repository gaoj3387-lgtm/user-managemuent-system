package co.jp.netwisdom.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.jp.netwisdom.dto.HobbyDto;
import co.jp.netwisdom.dto.UserinfoHobbyDto;
import co.jp.netwisdom.entity.UserinfoHobby;
import co.jp.netwisdom.mapper.UserinfoMapper;
import co.jp.netwisdom.service.inter.AjaxUserSearchServiceIf;

@Service
public class AjaxUserSearchService implements AjaxUserSearchServiceIf{
	
	//3.得到mapper
	@Autowired
	UserinfoMapper userinfoMapper;
	
	@Override
	public List<UserinfoHobbyDto>  ajaxUserSearch(String username, String sex, String major){
/*		 //1.得到session工厂
		SqlSessionFactory sqlSessionFactory = MyBatisUtil.getSqlSessionFactory();
		//2.得到session=>不会自已进行提交
		SqlSession sqlSession = sqlSessionFactory.openSession(false);*/

		List<UserinfoHobby> list;
		list = userinfoMapper.findUserInfoAndHobby(username, sex, major);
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
		
		for(UserinfoHobbyDto result: dtos){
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
		}
	return dtos;
	}
}
