package Exxceptionhandling01;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class IOexpection01 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
//		create a filereader to read the file 
		FileReader ab=new FileReader("A:/Java notes sir san/2.Data type (3).docx");
		BufferedReader cd = new BufferedReader(ab);
		String line;
		while((line=cd.readLine())!=null){
			System.out.println(line);
		}
//		close the bufferredreader
		cd.close();
	}

}
