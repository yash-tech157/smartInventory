package Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.Controller;

import java.util.Collections;
import java.util.concurrent.ExecutorService;

import javax.management.relation.Role;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.sun.java.swing.action.ActionManager;

import Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.repository.RoleRepository;
import Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.security.JwtUtil;

public class AuthController {
	   @Autowired
	    private ActionManager authenticationManager;

	    @Autowired
	    private JwtUtil jwtUtil;

	    @Autowired
	    private UserService userService;

	    @Autowired
	    private RoleRepository roleRepository;

	    @PostMapping("/login")
	    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
	        try {
	            authenticationManager.authenticate(
	                    new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
	            String token = jwtUtil.generateToken(req.getUsername());
	            return ResponseEntity.ok(new AuthResponse(token));
	        } catch (AuthenticationException e) {
	            return ResponseEntity.status(401).body("Invalid credentials");
	        }
	    }

	    @PostMapping("/register")
	    public ResponseEntity<?> register(@RequestBody User user) {
	        Role role = roleRepository.findByName("ROLE_STAFF").orElseGet(() -> roleRepository.save(new Role("ROLE_STAFF")));
	        ((Object) user).setRoles(Collections.singleton(role));
	        User saved = ExecutorService.saveUser(user);
	        saved.setPassword(null); // do not return password
	        return ResponseEntity.ok(saved);
	    }
	    

}
