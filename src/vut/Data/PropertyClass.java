/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vut.Data;

import java.text.NumberFormat;
import java.util.ArrayList;
//import java.util.Currency;

/**
 *
 * @author thato
 */


//problem domain contains business logic, as problem solvers we solve problems in PD class
// contains all methods to solve problems


public class PropertyClass {
    
    private String propertyRefNo, propertyType, area, agentName, agency, agentCustomer;
    private double sellingPrice;
    private boolean isDepositReg;
    
  
   final int TERM = 20*12; 
    
    public PropertyClass(){
     propertyRefNo = "";
     propertyType = "";
     area = "";
     agentName = "";
     agency ="";
     agentCustomer = "";
     sellingPrice = 0;
     isDepositReg = false;
       
    
    }
    

   public PropertyClass(String agentCustomer, String propertyRefNo, String propertyType, String area, double sellingPrice, boolean isDepositReg, String agentName, String agency) {
     this.propertyRefNo = propertyRefNo;
     this.propertyType = propertyType;
     this.area = area;
     this.agentName = agentName;
     this.agency = agency;
     this.agentCustomer = agentCustomer;
     this.sellingPrice = sellingPrice;
     this.isDepositReg = isDepositReg;
    }

    public String getPropertyRefNo() {
        return propertyRefNo;
    }

    public void setPropertyRefNo(String propertyRefNo) {
        this.propertyRefNo = propertyRefNo;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getAgency() {
        return agency;
    }

    public void setAgency(String agency) {
        this.agency = agency;
    }

    public String getAgentCustomer() {
        return agentCustomer;
    }

    public void setAgentCustomer(String agentCustomer) {
        this.agentCustomer = agentCustomer;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(double sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    public boolean isIsDepositReg() {
        return isDepositReg;
    }

    public void setIsDepositReg(boolean isDepositReg) {
        this.isDepositReg = isDepositReg;
    }
    
    public double calcDeposit(){
     double depAmt;
     
     final double DEP_PERC = 0.10;
     
     if(isDepositReg){
       
         depAmt = DEP_PERC * sellingPrice;
     }else{
       depAmt = 0;
     }
    
    return depAmt;
    
    }
    
    public double getLoan(){
        
        double deposit = calcDeposit();
        
        return sellingPrice - deposit;
    }
    
    public double calcMonthlyInstalment(){
        
      double loanAmount = getLoan();
      
       // monthly 
      final double RATE = 0.105 /12;
      
      double instalment = (loanAmount * RATE) / (1 - Math.pow(1 +RATE, -TERM));
      
      return instalment;
    }
    
    public double totPayment(){
        
        double instalment = calcMonthlyInstalment();
      
        return instalment * TERM;
   
    }
    
    public double totInterest(){
        
        double totpay = totPayment();
    
        return totpay - getLoan();
    }
    
    public double calc_Commission(){
      
        final double COMM = 0.05;
        return sellingPrice * COMM; 
    }

    @Override
    public String toString() {
        
        NumberFormat curr = NumberFormat.getCurrencyInstance();
        
      return   agentCustomer + "\t" + propertyRefNo +"\t" + propertyType+"\t" + area +"\t"+  curr.format(sellingPrice) +"\t"+ curr.format(calcDeposit())+ "\t"+ curr.format(getLoan()) + "\t" + curr.format(calcMonthlyInstalment()) + "\t"  + curr.format(totPayment())+ "\t"+ curr.format(totInterest())+ "\t" + agentName +"\t" + agency;
    }

   public static void Initialase() throws DataStorageException{
     PropertyDA.Initialase();
   }
    
   public static void terminate() throws DataStorageException{
    PropertyDA.terminate();
   }
    
   public  void AddProp(PropertyClass prop) throws DuplicateException{
    PropertyDA.AddProp(prop);
   }
   
public static PropertyClass FindSoldProp(String propertyRefNo) throws NotFoundException{
  return PropertyDA.FindSoldProp(propertyRefNo);
}

public static void UpdateAgentName(PropertyClass prop, String newagentName) throws NotFoundException{
  PropertyDA.UpdateAgentName(prop, newagentName);
}


 public  void DeleteSoldProp(PropertyClass prop) throws NotFoundException{
  PropertyDA.DeleteSoldProp(prop);
 }
 
 public static ArrayList<PropertyClass>getAll(String propcode){
  return PropertyDA.getAll(propcode);
 }
 
  public static ArrayList<PropertyClass>getAll(){
   return PropertyDA.getAll();
  }
  
  public static int countTownhouses(){
   return PropertyDA.countTownhouses();
  }


    
}
