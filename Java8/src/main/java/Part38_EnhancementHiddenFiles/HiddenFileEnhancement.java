package Part38_EnhancementHiddenFiles;

import java.io.File;

public class HiddenFileEnhancement {

	public static void main(String[] args) {
		
		File[] file = new File("C:\\Users\\haris\\OneDrive\\Desktop").listFiles(File::isHidden);
		
		for (File file2 : file) {
			System.out.println(file2.getName());
		}
	}

}
