package Part61_CreateOptionalClass;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.util.Optional;

import org.testng.annotations.Test;

public class OptionalExample {
	
	@Test
	public void testCreateEmpty() {
		Optional<String> optional = Optional.empty();
		assertFalse(optional.isPresent());
	}
	
	@Test
	public void testOf() {
		String name ="agni";
		Optional<String> optional = Optional.of(name);
		assertTrue(optional.isPresent());
	}
	
	@Test
	public void testOfNullable() {
		String name ="agni";
		name= null;
		Optional<String> optional = Optional.ofNullable(name);
		assertTrue(optional.isEmpty());
	}
	


	
}



