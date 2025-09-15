package exam.test21;

import org.springframework.beans.BeansException;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	static ClassPathXmlApplicationContext ctx;
	
	public static void main(String[] args) {
		try {
			ctx = new ClassPathXmlApplicationContext("exam/test21/beans.xml");

			Car car = (Car) ctx.getBean("car");
			
			Engine engine = (Engine) ctx.getBean("engine");
			engine.setMaker("Hyundai");
			engine.setCc(1997);
			
			if (car != null)
				System.out.println("car != null");
			
			if (engine != null)
				System.out.println("engine != null");

			System.out.println(car);
			
			
		} catch (BeansException e) {
			e.printStackTrace();
			ctx.close();
		}
	}
}