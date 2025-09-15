package exam.test08;

import org.springframework.beans.BeansException;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	static ClassPathXmlApplicationContext ctx;
	
	public static void main(String[] args) {
		try {
			ctx = new ClassPathXmlApplicationContext("exam/test08/beans.xml");

			Car car1 = (Car) ctx.getBean("car1");
			System.out.println(car1);
			
			Car car2 = (Car) ctx.getBean("car2");
			System.out.println(car2);
			
			Engine engine = car1.engine;
			engine.cc = 3000;
			
			System.out.println(car1);
			System.out.println(car2);
			
			
			
		} catch (BeansException e) {
			e.printStackTrace();
			ctx.close();
		}
	}
}