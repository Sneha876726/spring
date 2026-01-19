package com.core;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

import org.springframework.core.io.Resource;

public class ResourceInjection {

	private Resource file;

	public ResourceInjection() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ResourceInjection(Resource file) {
		super();
		this.file = file;
	}

	public Resource getFile() {
		return file;
	}

	public void setFile(Resource file) {
		this.file = file;
	}

	public void process() { //method to process the injected doc from the bean
		String path="D:\\insurence\\Insurance Domain Project  Final.pdf";

		String newPath="sneha.pdf";
		//get the stream of bytes
		try {
		InputStream is= file.getInputStream();
		//OutputStream os=new FileOutputStream(path+file.getFilename());

		OutputStream os=new FileOutputStream(path+newPath);
		int c;
		//write the content of the file from the bean to the destination file
		while((c=is.read())!= -1) { //-1 rep EOF
			os.write(c);
		}
		}
		catch(Exception e) {
			e.printStackTrace();

		}
	}

}