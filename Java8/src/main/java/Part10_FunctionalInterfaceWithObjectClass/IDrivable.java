package Part10_FunctionalInterfaceWithObjectClass;

@FunctionalInterface
public interface IDrivable {
	
	void drive();
	boolean equals(Object obj);
	int hashCode();
	
}
