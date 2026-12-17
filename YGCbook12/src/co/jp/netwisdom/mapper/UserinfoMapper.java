package co.jp.netwisdom.mapper;

import java.util.List;

import co.jp.netwisdom.entity.Userinfo;
import co.jp.netwisdom.entity.UserinfoHobby;

/**
 * 
 * @author 徐向东 2019.4.5
 *
 */
public interface UserinfoMapper {
	
	public void save(Userinfo userinfo);
	
	public void delUserInfo(String username);
	
	public List<UserinfoHobby> findUserInfoAndHobby(String username, String sex, String major);
	
	public Userinfo checkUserNm(String username);
	
	public List<UserinfoHobby> findUserInfoAndHobbyByUsername(String username);
	
}
