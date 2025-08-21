package Part13_DefaultMethodsHandsOn;

public interface Browse {
	
	void browse();
	default void playMedia() {
		 System.out.println("Browse media Player");
	}

}
