package co.jp.netwisdom.service.inter;

import java.util.List;

import co.jp.netwisdom.dto.UserinfoHobbyDto;


public interface UserUpdateInitServiceIf {
	
	public List<UserinfoHobbyDto> userUpdateInit(String username);
}
