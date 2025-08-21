package Part11_FunctionalInterfaceWithInheritance;

@FunctionalInterface
public interface IChild extends IParent {

	void love();
	void hate();
}
