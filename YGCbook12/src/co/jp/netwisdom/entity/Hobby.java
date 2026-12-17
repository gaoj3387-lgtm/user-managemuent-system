package co.jp.netwisdom.entity;
/**
 * 
 * @author 徐向东 2019.4.5
 *
 */
public class Hobby {
	//用户名
	private String username;
	//爱好
	private String hobby;
	public String getUsername() {
		return username;
	}
	/**
	 * 
	 * @param ユーザーネームを設定する
	 */
	public void setUsername(String username) {
		this.username = username;
	}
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
	public Hobby(String username, String hobby) {
		super();
		this.username = username;
		this.hobby = hobby;
	}
	public Hobby() {
		super();
	}
	
}
