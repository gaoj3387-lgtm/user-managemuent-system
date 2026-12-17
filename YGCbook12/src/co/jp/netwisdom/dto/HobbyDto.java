package co.jp.netwisdom.dto;
/**
 * 
 * @author 徐向东 2019.4.5
 *
 */
public class HobbyDto {

	//爱好
	private String hobby;
	
	
	/**
	 * 
	 * @param ユーザーネームを取得する
	 */
	public String getHobby() {
		return hobby;
	}
	public void setHobby(String hobby) {
		this.hobby = hobby;
	}
	public HobbyDto(String hobby) {
		super();
		this.hobby = hobby;
	}
	public HobbyDto() {
		super();
	}
	
}
