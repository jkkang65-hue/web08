package exam.test09;

import org.springframework.beans.BeansException;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	static ClassPathXmlApplicationContext ctx;
	
	public static void main(String[] args) {
		try {
			ctx = new ClassPathXmlApplicationContext("exam/test09/beans.xml");

			Car car1 = (Car) ctx.getBean("car1");
			for (Tire tire : car1.getTires()) {
				System.out.println(tire);
			}
			

			
			
			
		} catch (BeansException e) {
			e.printStackTrace();
			ctx.close();
		}
	}
}