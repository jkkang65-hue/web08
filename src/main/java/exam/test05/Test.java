package exam.test05;

import org.springframework.beans.BeansException;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	static ClassPathXmlApplicationContext ctx;
	
	public static void main(String[] args) {
		try {
			ctx = new ClassPathXmlApplicationContext("exam/test05/beans.xml");

			Score score1 = (Score)ctx.getBean("score1");
			System.out.println("score1 : " + score1);
		} catch (BeansException e) {
			e.printStackTrace();
			ctx.close();
		}
	}
}