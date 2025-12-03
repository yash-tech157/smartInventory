package Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.config;

import org.springframework.context.annotation.Bean;

public class DataSeeder {

	
	private static final String ADMIN_USERNAME = "admin";
	private static final String ADMIN_PASSWORD = "admin123";
	private static final String ADMIN_FULLNAME = "Administrator";
	
	@Bean
	
	CommandLineRunner seedDatabase(RoleRepository roleRepository, UserRepository userRepository, userService userService) {
		
		return args-> {
			 // Create roles if missing
            Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                    .orElseGet(() -> roleRepository.save(new Role("ROLE_ADMIN")));
            Role staffRole = roleRepository.findByName("ROLE_STAFF")
                    .orElseGet(() -> roleRepository.save(new Role("ROLE_STAFF")));

            // Create admin user if missing
            Optional<User> existing = userRepository.findByUsername(ADMIN_USERNAME);
            if (existing.isEmpty()) {
                User admin = new User();
                admin.setUsername(ADMIN_USERNAME);
                admin.setPassword(ADMIN_PASSWORD); // will be hashed in userService.saveUser
                admin.setFullName(ADMIN_FULLNAME);
                admin.setRoles(Set.of(adminRole));
                userService.saveUser(admin);
                System.out.println("==> Admin user created: username=" + ADMIN_USERNAME + " password=" + ADMIN_PASSWORD);
            } else {
                System.out.println("==> Admin user already exists: " + ADMIN_USERNAME);
            }
		}
	}

}
