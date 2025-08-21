package Part13_DefaultMethodsHandsOn;

public class Chrome implements Browse {

	

	@Override
	public void browse() {
		// TODO Auto-generated method stub
		System.out.println("chrome browser");
		
	}
	
	@Override
	public void playMedia() {
		 System.out.println("Browse media Player - Chrome Browser");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Chrome chrome = new Chrome();
		chrome.browse();
		chrome.playMedia();
		

	}

}
