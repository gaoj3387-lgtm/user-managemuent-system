package co.jp.netwisdom.mapper;

/**
 * 
 * @author 徐向东 2019.4.5
 *
 */
public interface HobbyMapper {
	
	public void save(String username,String hobby);
	
	public void delHobby(String username);
	
}
