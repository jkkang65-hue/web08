package exam.test10;

import java.util.Map.Entry;

import org.springframework.beans.BeansException;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	static ClassPathXmlApplicationContext ctx;
	
	public static void main(String[] args) {
		try {
			ctx = new ClassPathXmlApplicationContext("exam/test10/beans.xml");

			System.out.println("[Properties 타입] -----------------------------------------------------");
			
			Tire spareTire = (Tire)ctx.getBean("spareTire");
			for (Entry<Object, Object> entry : spareTire.getSpec().entrySet()) {
				System.out.println(entry.getKey() + ":" + entry.getValue());
			}
			
			System.out.println("[Map 타입] -----------------------------------------------------");
			Car car1 = (Car)ctx.getBean("car1");
			for (Entry<String, Object>entry : car1.getOptions().entrySet()) {
				System.out.println(entry.getKey() + ":" + entry.getValue());
			}
			
		} catch (BeansException e) {
			e.printStackTrace();
			ctx.close();
		}
	}
}