package util;

import model.Customer;

import java.io.*;
import java.util.List;

public class FileManager {

    private static final String reportFile = "files/carList.dat";

    public static void saveToFile(Repository<Customer> repo){
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(reportFile))){
            oos.writeObject(repo.getAll());
            System.out.println("Saved.");
        } catch (IOException e){
            System.out.println("Save Error!");
            e.printStackTrace();
        }
    }

    public static void loadFromFile(Repository<Customer> repo){
        File file = new File(reportFile);
        if(!file.exists()) return;

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(reportFile))){
            List<Customer> customers = (List<Customer>) ois.readObject();
            for(Customer c : customers){
                repo.add(c);
            }
            System.out.println("All cars loaded from file.");
        }catch(Exception e){
            System.out.println("Load error.");
            e.printStackTrace();
        }
    }
}
