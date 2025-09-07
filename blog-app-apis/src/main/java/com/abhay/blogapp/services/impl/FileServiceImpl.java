package com.abhay.blogapp.services.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.abhay.blogapp.services.FileService;

@Service
public class FileServiceImpl implements FileService{

	@Override
	public String uploadImage(String path, MultipartFile file) throws IOException {
		// TODO Auto-generated method stub
		
		String fileName = file.getOriginalFilename();
		
		String randomId=UUID.randomUUID().toString();
		String randomFileName = randomId.concat(fileName.substring(fileName.lastIndexOf(".")));
		// Full path where the file will be stored
		String filePath = path + File.separator + randomFileName;
		
		// Create directories if they do not exist
		File f = new File(path);
		if (!f.exists()) {
			f.mkdirs(); // Create the directory structure
		}
		Files.copy(file.getInputStream(), Paths.get(filePath));
		// Return the file name
		return randomFileName;
	}

	@Override
	public InputStream getReSource(String path, String fileName) throws FileNotFoundException {
		// TODO Auto-generated method stub
		String fullPath = path + File.separator + fileName;
		InputStream is = new FileInputStream(fullPath);
		return is;
	}

	
}
