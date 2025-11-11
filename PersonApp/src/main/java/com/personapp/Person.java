package com.personapp;

import java.io.File;

public class Person {
	 private String name;
	    private int age;
	    private int id;
	    private String imagePath;
	    public String getImageFilename() {
	        if (imagePath == null) return null;
	        return imagePath.substring(imagePath.lastIndexOf(File.separator) + 1);
	    }


	    public String getImagePath() {
	        return imagePath;
	    }

	    public void setImagePath(String imagePath) {
	        this.imagePath = imagePath;
	    }
	    public int getId() {
	    	return id;
	    }
	    public void setId(int id) {
	    	this.id = id;
	    }
	    public String getName() {
	        return name;
	    }

	    // Setter for name
	    public void setName(String name) {
	        this.name = name;
	    }

	    // Getter for age
	    public int getAge() {
	        return age;
	    }

	    // Setter for age
	    public void setAge(int age) {
	        this.age = age;
	    }
	    
	    
	    

}
