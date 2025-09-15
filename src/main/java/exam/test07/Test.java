package exam.test07;

import org.springframework.beans.BeansException;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	static ClassPathXmlApplicationContext ctx;
	
	public static void main(String[] args) {
		try {
			ctx = new ClassPathXmlApplicationContext("exam/test07/beans.xml");

			Car car1 = (Car) ctx.getBean("car1");
			System.out.println(car1);
			
			Engine engine = (Engine) ctx.getBean("engine1");
			engine.cc = 3000;
			System.out.println(car1);
			
			
		} catch (BeansException e) {
			e.printStackTrace();
			ctx.close();
		}
	}
}