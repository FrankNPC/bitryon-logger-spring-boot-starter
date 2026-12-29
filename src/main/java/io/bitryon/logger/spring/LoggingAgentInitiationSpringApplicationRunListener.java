package io.bitryon.logger.spring;

import org.springframework.boot.ConfigurableBootstrapContext;
import org.springframework.boot.SpringApplicationRunListener;

/**
 * Used to load LoggingAgentInitiation in spring META-INF/spring.factories before any classes loaded. Or can do it in main method. See bitryon-logger/README.md and bitryon-logging-java-spring-example
 */
public class LoggingAgentInitiationSpringApplicationRunListener implements SpringApplicationRunListener {
	
	/**
	 * constructor
	 */
	public LoggingAgentInitiationSpringApplicationRunListener() {}
	
	public void starting(ConfigurableBootstrapContext bootstrapContext) {
		io.bitryon.logger.boostrap.LoggingAgentInitiation.premain(null);
	}
}
