package sn.isi.l3gl.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = ProductInventoryApplication.class)  // ✅ indiquer explicitement la classe
class ProductInventoryApplicationTests {

	@Test
	void contextLoads() {
	}
}