package co.jp.netwisdom.utils;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import co.jp.netwisdom.mapper.HobbyMapper;
public class Test {
	public static void main(String[] args) {
	    //1.得到session工厂
		SqlSessionFactory sqlSessionFactory = MyBatisUtil.getSqlSessionFactory();
		//2.得到session=>不会自已进行提交
		SqlSession sqlSession = sqlSessionFactory.openSession(false);
		//3.得到mapper
		HobbyMapper hobbyMapper = sqlSession.getMapper(HobbyMapper.class);
		try{
			//4.发出请求，执行数据库操作
			hobbyMapper.save("aaa","0");
			sqlSession.commit();
		}catch(Exception e){
			System.out.print("抓到错误了!!!");
			sqlSession.rollback();
		}finally {
			sqlSession.close();
		}
	}
}
