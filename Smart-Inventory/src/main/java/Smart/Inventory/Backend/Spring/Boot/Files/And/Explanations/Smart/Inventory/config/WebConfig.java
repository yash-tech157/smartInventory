package Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.config;

import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import lombok.Value;

public class WebConfig implements WebMvcConfigurer  {
	   @Value("${app.cors.allowedOrigins}")
	    private String allowedOrigins;

	    @Override
	    public void addCorsMappings(CorsRegistry registry) {
	        registry.addMapping("/**")
	                .allowedOrigins(allowedOrigins)
	                .allowedMethods("*")
	                .allowedHeaders("*");
//	        .allowedOrigins("*");
	       
	        
	        
	        
	    }
}
