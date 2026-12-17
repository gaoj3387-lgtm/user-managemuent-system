package co.jp.netwisdom.utils;
import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import co.jp.netwisdom.entity.Userinfo;
import co.jp.netwisdom.entity.UserinfoHobby;
import co.jp.netwisdom.mapper.UserinfoMapper;
public class Test2 {
	public static void main(String[] args) {
	    //1.得到session工厂
		SqlSessionFactory sqlSessionFactory = MyBatisUtil.getSqlSessionFactory();
		//2.得到session=>不会自已进行提交
		SqlSession sqlSession = sqlSessionFactory.openSession(false);
		//3.得到mapper
		UserinfoMapper userinfoMapper = sqlSession.getMapper(UserinfoMapper.class);
		try{
			List<UserinfoHobby> list = userinfoMapper.findUserInfoAndHobbyByUsername("aaa");
			sqlSession.commit();
			System.out.print(list.size());
		}catch(Exception e){
			System.out.print("抓到错误了!!!");
			sqlSession.rollback();
			throw e;
		}finally {
			sqlSession.close();
		}
	}
}
