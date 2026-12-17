package co.jp.netwisdom.service.inter;

import java.util.List;


import co.jp.netwisdom.dto.UserinfoHobbyDto;



public interface UserSearchServiceIf {
	
	
	public List<UserinfoHobbyDto> userSearch(String username, String sex, String major);
}
