/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vut.Data;


import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author thato
 */

// problem domain handles how the data will be stored/ retreive
public class PropertyDA {
    
    private static ArrayList<PropertyClass> arProp;
    private static final String propfile = "property.dat" ;
  
         //important master!!
   public static void Initialase() throws DataStorageException{
   
       try{
              // read data from our class property
          FileInputStream fis = new FileInputStream(propfile);
          ObjectInputStream objRead = new ObjectInputStream(fis);
          arProp = (ArrayList<PropertyClass>) objRead.readObject();
          objRead.close();
       
       }catch(FileNotFoundException ex){

     JOptionPane.showMessageDialog(null,"No data in the file" + ex.getMessage());
          arProp = new ArrayList<>();
   }    catch (IOException ex) {
       throw new DataStorageException("No data to read "+ex.getMessage());
        } catch (ClassNotFoundException ex) {
       JOptionPane.showMessageDialog(null,ex.getMessage());

    }
       
   }
   
   public static void terminate() throws DataStorageException{
       
       try{ 
                                      
        FileOutputStream fos = new FileOutputStream(propfile);
        ObjectOutputStream objwrite = new ObjectOutputStream(fos);
        
        objwrite.writeObject(arProp);
        objwrite.close();
       }catch(FileNotFoundException ex){
       JOptionPane.showMessageDialog(null, ex.getMessage());
       
       } catch (IOException ex) {
          throw new DataStorageException("Cannot write "+ex.getMessage());
        }
      
       
   
   }
   
   public static void AddProp(PropertyClass prop) throws DuplicateException{
    
       boolean duplicate = false;
        
        for(int i = 0; i <arProp.size()&&!duplicate; i++){
           if(arProp.get(i).getPropertyRefNo().equals(prop.getPropertyRefNo())){
           
            duplicate=true;
            
           
            }
        }
        
        if(duplicate){
         throw new DuplicateException("This property already exists");
        
        }else{
         arProp.add(prop);
          JOptionPane.showMessageDialog(null, "Property Added Successfully!!");
        }
        
        
   }

                                            //RefNo
public static PropertyClass FindSoldProp(String propertyRefNo) throws NotFoundException{
    boolean found = false;
    PropertyClass prop = null;
    
    for(int i = 0; i < arProp.size()&&!found; i++){
        prop = arProp.get(i);
       
      if(arProp.get(i).getPropertyRefNo().equals(propertyRefNo)){
       found = true;
        JOptionPane.showMessageDialog(null, "Found Sold Property Successfully!");
      }
    }
    
  if(found){
    return prop;
  }else{
    throw new NotFoundException( propertyRefNo + "Not found");
  }
    
   }
  
  
  public static void UpdateAgentName(PropertyClass prop, String newagentName) throws NotFoundException{
  
  boolean found = false;
  for(int i = 0; i< arProp.size()&&!found; i++){
  if(arProp.get(i).getPropertyRefNo().equals(prop.getPropertyRefNo())){
     arProp.get(i).setAgentName(newagentName);
     found = true;
     JOptionPane.showMessageDialog(null, "Agent name updated successfully!");
 
  }
  }
  
  if(!found){
   throw new NotFoundException(prop.getPropertyRefNo() + "Not found for Updating");
  }
  
  }
  
  public static void DeleteSoldProp(PropertyClass prop) throws NotFoundException{
  boolean found = false;
  
  for( int i = 0; i< arProp.size()&&!found; i++){
  if (arProp.get(i).getPropertyRefNo().equals(prop.getPropertyRefNo())){
   found = true;
   
   arProp.remove(i);
    JOptionPane.showMessageDialog(null, "Sold property deleted successfully!");
  }
  }
  
  if(!found){
    throw new NotFoundException(prop.getPropertyRefNo() + "Not found for deleting");
  }
  
  }
  
  public static ArrayList<PropertyClass> getAll(String propcode) {
    
    ArrayList<PropertyClass> arP = new ArrayList<>();

    for (PropertyClass prop : arProp) {
        if (prop.getAgentCustomer().equals(propcode)) {
            arP.add(prop); // Add to the new list
        }
    }

    return arP; //  Return filtered list, not the master list
}

  
  public static ArrayList<PropertyClass>getAll(){
    return arProp;
  }
  
  public static int countTownhouses(){
    int cntcountTownhouses = 0;
    
    for(int i =0; i < arProp.size(); i++){
      if(arProp.get(i).getPropertyType().equals("TownHouse")){
        
          cntcountTownhouses ++;
      }
    }
    return cntcountTownhouses;
  }
       
       
}
