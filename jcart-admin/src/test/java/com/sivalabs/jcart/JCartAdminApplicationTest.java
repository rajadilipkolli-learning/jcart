/**
 *
 */
package com.sivalabs.jcart;

import com.sivalabs.jcart.admin.web.controllers.HomeController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Siva
 *
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
		properties = "jcart.admin.http-redirect.enabled=false")
class JCartAdminApplicationTest {

	@Autowired
	private HomeController homeController;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Test
	void contextLoads() {
		assertThat(homeController).isNotNull();
	}

	@Test
	void loadsDevelopmentSeedData() {
		assertThat(jdbcTemplate.queryForObject("select count(*) from role_permission", Integer.class))
				.isPositive();
	}

}
