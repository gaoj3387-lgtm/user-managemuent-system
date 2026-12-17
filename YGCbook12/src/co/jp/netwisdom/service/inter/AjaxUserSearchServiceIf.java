package co.jp.netwisdom.service.inter;

import java.util.List;

import co.jp.netwisdom.dto.UserinfoHobbyDto;

public interface AjaxUserSearchServiceIf {
	
	public List<UserinfoHobbyDto>  ajaxUserSearch(String username, String sex, String major);
}
