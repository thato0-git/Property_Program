/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vut.Data;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;



/**
 *
 * @author thato
 */

         //suppose to be =AddSellingProperty class
public class AddSellingProperty extends JFrame {

    JLabel lblPropRefNo = new JLabel("Prop Ref No:");
    JLabel lblPropertyType = new JLabel("Property Type");
    JLabel lblAgency = new JLabel("Agency:");
    JLabel lblArea = new JLabel("Area:");
    JLabel lblSellingPrice = new JLabel("Selling Price:");
    JLabel lblIsDepRequired = new JLabel("is Deposit Required");
    JLabel lblAgentName = new JLabel("Agent Name:");
    JLabel lblCustomer = new JLabel("Customer:");

    JTextArea txtPropRefNo = new JTextArea();
    JComboBox cmbPropertyType = new JComboBox();
    JComboBox cmbAgency = new JComboBox();
    JTextArea txtArea = new JTextArea();
    JTextArea txtSellingPrice = new JTextArea();
    JRadioButton RadNo = new JRadioButton("No");
    JRadioButton RadYes = new JRadioButton("yes");
    JTextArea txtAgentName = new JTextArea();
    JTextArea txtCustomer = new JTextArea();

    JButton btnAdd = new JButton("Add Porperty");
    JButton btnClear = new JButton("Clear");
    JButton btnClose = new JButton("Close");

    private ArrayList<PropertyClass> arProp;

    public AddSellingProperty(ArrayList<PropertyClass> arProp) {

        this.arProp = arProp;

        JPanel pnl = new JPanel();
        pnl.setLayout(null);
        
        cmbPropertyType.addItem("House");
        cmbPropertyType.addItem("TownHouse");
        cmbPropertyType.addItem("Flat");
        
        cmbAgency.addItem("LeapFrog");
          cmbAgency.addItem("Realnet");
            cmbAgency.addItem("Remax");
       
        pnl.add(lblPropRefNo); pnl.add(lblPropertyType); pnl.add(lblAgency); pnl.add(lblArea);pnl.add(lblSellingPrice);
        pnl.add(lblIsDepRequired);pnl.add(lblAgentName);pnl.add(lblCustomer);pnl.add(txtPropRefNo);pnl.add(cmbPropertyType);
        pnl.add(cmbAgency);pnl.add(txtArea);pnl.add(txtSellingPrice);pnl.add(RadNo);pnl.add(RadYes);pnl.add(txtAgentName);
        pnl.add(txtCustomer); pnl.add(btnAdd); pnl.add(btnClear); pnl.add(btnClose);
        
        lblPropRefNo.setBounds(10,20,140,20); txtPropRefNo.setBounds(100,20,140,20);
        lblPropertyType.setBounds(10,50,140,20); cmbPropertyType.setBounds(100,50,140,20);
        lblAgency.setBounds(10,80,140,20);  cmbAgency.setBounds(100,80,140,20);
        lblArea.setBounds(10,110,140,20);    txtArea.setBounds(100,110,140,20);
        lblSellingPrice.setBounds(10,140,140,20); txtSellingPrice.setBounds(100,140,140,20);
        lblIsDepRequired.setBounds(10,170,140,20); RadYes.setBounds(160,170,120,20); RadNo.setBounds(210,170,120,20);
        lblAgentName.setBounds(10,200,140,20);  txtAgentName.setBounds(100,200,140,20);
        lblCustomer.setBounds(10,230,140,20);  txtCustomer.setBounds(100,230,140,20);
            
         btnAdd.setBounds(10,270,140,20); btnClear.setBounds(140,270,140,20);  btnClose.setBounds(270,270,140,20);
         
         setContentPane(pnl);
         
         btnAdd.addActionListener(new btnAddEvent());
         btnClear.addActionListener(new btnClear());
         btnClose.addActionListener(new btnCloseEvent());
         
        

    }

    private class btnCloseEvent implements ActionListener {

      
        @Override
        public void actionPerformed(ActionEvent e) {
        dispose();
        }
    }

    private class btnClear implements ActionListener {

       

        @Override
        public void actionPerformed(ActionEvent e) {
          txtPropRefNo.setText("");
          txtPropRefNo.requestFocus();
          cmbPropertyType.setSelectedIndex(0);
          cmbAgency.setSelectedIndex(0);
          txtArea.setText("");
          txtSellingPrice.setText("");
          RadYes.setSelected(false);
          RadNo.setSelected(false);
          txtAgentName.setText("");
          txtCustomer.setText("");
          
        }
    }



  

    private class btnAddEvent implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            
            try{
             
           PropertyClass objProp = getAddSellingProperty();
          // PropertyClass.AddProp(objClass);
         // objProp.AddProp(objProp);
            PropertyDA.AddProp(objProp);
            }catch(DuplicateException ex){
            
            JOptionPane.showMessageDialog(null, ex.getMessage());
            }
          
        
        }

        private PropertyClass getAddSellingProperty() {
            
        String propertyRefNo, propertyType, area, agentName, agency, agentCustomer;
        double sellingPrice;
        boolean isDepositReg;
     
         propertyRefNo =txtPropRefNo.getText();
         propertyType = cmbPropertyType.getSelectedItem().toString();
         agency = cmbAgency.getSelectedItem().toString();
         area = txtArea.getText();
         sellingPrice = Integer.parseInt(txtSellingPrice.getText());
        
         if(RadYes.isSelected()){
          isDepositReg = true;
         }else{
          isDepositReg = false;
         }
         
         agentName = txtAgentName.getText();
         agentCustomer = txtCustomer.getText();
         
        PropertyClass objProperty = new PropertyClass(agentCustomer,propertyRefNo,propertyType,area,sellingPrice,isDepositReg,agentName,agency);
         
          return objProperty;
        }

       
    }

  
   

}
