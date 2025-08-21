package Part4_MethodArguments;

public class Runner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Friend friend = new Friend();
		friend.canManage(new IManageable() {
			
			@Override
			public void manage() {
				// TODO Auto-generated method stub
				System.out.println("anonymous inner classs");
				
			}
		});

	}

}
