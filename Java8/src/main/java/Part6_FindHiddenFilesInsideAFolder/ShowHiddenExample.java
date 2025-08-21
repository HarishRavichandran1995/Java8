package Part6_FindHiddenFilesInsideAFolder;

import java.io.File;
import java.io.FileFilter;

public class ShowHiddenExample {

	FileFilter filter;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		File[] file = new File("C:\\Users\\haris\\OneDrive\\Desktop").listFiles(new FileFilter() {
			
			@Override
			public boolean accept(File file) {
				// TODO Auto-generated method stub
				return file.isHidden();
			}
		});
		
		for (File file2 : file) {
			System.out.println(file2.getName());
			
		}

	}

}
