package com.htc.ems.serviceImpl;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import com.htc.ems.model.Allocation;
import com.htc.ems.model.Employee;
import com.htc.ems.model.Skill;
import com.htc.ems.model.Training;

public class Serialise {
	public static void serializeEmployee(Employee emp,String path) throws Exception{
		try(FileOutputStream fos=new FileOutputStream(path);
			ObjectOutputStream oos=new ObjectOutputStream(fos)){
			oos.writeObject(emp);
		}
	}
	public static Employee deserializeEmployee (String path) throws Exception{
		try(FileInputStream fis=new FileInputStream(path);
				ObjectInputStream ois=new ObjectInputStream(fis)){
			return (Employee) ois.readObject();
		}
	}

	public static void serializeSkill(Skill s, String path) throws Exception{
		try(FileOutputStream fos=new FileOutputStream(path);
			ObjectOutputStream oos=new ObjectOutputStream(fos)){
			oos.writeObject(s);
		}
	}
	public static Skill deserializeSkill(String path) throws Exception{
		try(FileInputStream fis=new FileInputStream(path);
			ObjectInputStream ois=new ObjectInputStream(fis)){
			return (Skill) ois.readObject();
		}
	}

	public static void serializeTraining(Training t, String path) throws Exception{
		try(FileOutputStream fos=new FileOutputStream(path);
			ObjectOutputStream oos=new ObjectOutputStream(fos)){
			oos.writeObject(t);
		}
	}
	public static Training deserializeTraining(String path) throws Exception{
		try(FileInputStream fis=new FileInputStream(path);
			ObjectInputStream ois=new ObjectInputStream(fis)){
			return (Training) ois.readObject();
		}
	}

	public static void serializeAllocation(Allocation a, String path) throws Exception{
		try(FileOutputStream fos=new FileOutputStream(path);
			ObjectOutputStream oos=new ObjectOutputStream(fos)){
			oos.writeObject(a);
		}
	}
	public static Allocation deserializeAllocation(String path) throws Exception{
		try(FileInputStream fis=new FileInputStream(path);
			ObjectInputStream ois=new ObjectInputStream(fis)){
			return (Allocation) ois.readObject();
		}
	}
}