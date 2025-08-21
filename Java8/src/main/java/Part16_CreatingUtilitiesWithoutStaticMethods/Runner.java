package Part16_CreatingUtilitiesWithoutStaticMethods;

public class Runner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name1="AGNI";
		String name2="agni";
		
		IStringUtils iStringUtils = new StringUtilsImple();
		String convertToLowerCase = iStringUtils.convertToLowerCase(name1);
		String convertToUpperCase = iStringUtils.convertToUpperCase(name2);
		
		System.out.println("Lower Case " + convertToLowerCase);
		System.out.println("Upper Case " + convertToUpperCase);

	}

}
