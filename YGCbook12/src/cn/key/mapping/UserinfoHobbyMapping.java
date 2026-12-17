package cn.key.mapping;

import java.sql.ResultSet;
import java.sql.SQLException;

import co.jp.netwisdom.entity.UserinfoHobby;
import cn.key.dbManager.IResultSetMapping;

public class UserinfoHobbyMapping implements IResultSetMapping{

	@Override
	public UserinfoHobby mapping(ResultSet rs) throws SQLException {
		int i = 1;
		UserinfoHobby userinfoHobby = new UserinfoHobby(rs.getString(i++), rs.getString(i++), 
				rs.getString(i++), rs.getString(i++), rs.getString(i++), rs.getString(i++));
		return userinfoHobby;
	}
}
