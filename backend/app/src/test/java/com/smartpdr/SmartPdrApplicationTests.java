package com.smartpdr;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"spring.datasource.url=jdbc:h2:mem:smartpdr_test;DB_CLOSE_DELAY=-1",
		"spring.datasource.driver-class-name=org.h2.Driver",
		"spring.datasource.username=sa",
		"spring.datasource.password=",
		"spring.flyway.enabled=false",
		"spring.jpa.hibernate.ddl-auto=create-drop",
		"smartpdr.jwt.secret=01234567890123456789012345678901",
		"smartpdr.jwt.expiration-millis=86400000"
})
class SmartPdrApplicationTests {

	@Test
	void contextLoads() {
	}
}