package Smart.Inventory.Backend.Spring.Boot.Files.And.Explanations.Smart.Inventory.security;

public class JwtUtil {

	private String secret;
	
	private long jwtExpirationMs;
	
	
	public String generateToken(String username) {
		return Jwts.builder()
				.setSubject(username)
				.setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMS))
				.signWith(SignatureAlgorithm.HS512, secret)
				.compact();
	}
	   public String extractUsername(String token) {
	        return extractClaim(token, Claims::getSubject);
	    }

	    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
	        final Claims claims = Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody();
	        return claimsResolver.apply(claims);
	    }

	    public boolean validateToken(String token, String username) {
	        final String extracted = extractUsername(token);
	        return (extracted.equals(username) && !isTokenExpired(token));
	    }

	    private boolean isTokenExpired(String token) {
	        final Date expiration = extractClaim(token, Claims::getExpiration);
	        
	        return expiration.before(new Date());
}
