package com.example.TrujillanosSAC;

import com.example.TrujillanosSAC.repository.DetalleOrdenCompraRepository;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.ActiveProfiles;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class TrujillanosSacApplicationTests {
    @Autowired
    ApplicationContext context;

	@Test
	void contextLoads() {
		assertThat(context.getBean("comprasDetalleOrdenCompraRepository"))
				.isInstanceOf(com.example.TrujillanosSAC.repository.DetalleOrdenCompraRepository.class);
	}

}
