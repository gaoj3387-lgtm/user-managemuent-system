package co.jp.netwisdom.utils;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import co.jp.netwisdom.mapper.HobbyMapper;
public class Test1 {
	public static void main(String[] args) {
	    //1.得到session工厂
		SqlSessionFactory sqlSessionFactory = MyBatisUtil.getSqlSessionFactory();
		//2.得到session=>不会自已进行提交
		SqlSession sqlSession = sqlSessionFactory.openSession(false);
		try{
			//3.得到mapper
			HobbyMapper hobbyMapper = sqlSession.getMapper(HobbyMapper.class);
			//4.发出请求，执行数据库操作
			hobbyMapper.delHobby("aaa");
			sqlSession.commit();
		}catch(Exception e){
			sqlSession.rollback();
	        System.out.print("抓到错误了!!!");
		}finally {
			sqlSession.close();
		}
	}
}
