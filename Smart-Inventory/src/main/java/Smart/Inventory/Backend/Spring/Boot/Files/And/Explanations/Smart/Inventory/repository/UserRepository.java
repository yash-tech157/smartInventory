package Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.repository;

public interface UserRepository extends JpaRepository<User, Long>{
		Optional<User> findByUsername(String username);
		
}
