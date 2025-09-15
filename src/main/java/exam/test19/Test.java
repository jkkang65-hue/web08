package exam.test19;

import org.springframework.beans.BeansException;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	static ClassPathXmlApplicationContext ctx;
	
	public static void main(String[] args) {
		try {
			ctx = new ClassPathXmlApplicationContext("exam/test19/beans.xml");

			Car car1 = (Car) ctx.getBean("car1");
			
			System.out.println(car1.getEngine());
			
			
			
		} catch (BeansException e) {
			e.printStackTrace();
			ctx.close();
		}
	}
}