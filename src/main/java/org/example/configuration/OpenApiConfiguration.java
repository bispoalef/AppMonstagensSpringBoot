package org.example.configuration;

import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {

	// 2. Adicionei o ":1.0.0" no final. Se esquecer de por no YML, ele usa esse valor e não trava a aplicação!
	@Value("${project.version:1.0.0}")
	private String projectVersion;

	@Bean
	public GroupedOpenApi groupApisPedidos() {
		return GroupedOpenApi.builder().group("pedidos").pathsToMatch("/v1/pedidos/**")
				.addOpenApiCustomizer(openApi -> openApi.info(new Info().title("Pedidos")
						.version(projectVersion))).build();
	}
}