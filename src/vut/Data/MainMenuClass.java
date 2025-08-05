/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vut.Data;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.*;
import vut.Data.*;

/**
 *
 * @author thato
 */
public class MainMenuClass extends JFrame {

    JMenuItem miaddProp, midisplay, misearch, miupdate, micount, midelete, miexit;

    JMenu mifile, miprop;

    JTextArea taView = new JTextArea();

    private ArrayList<PropertyClass> arProp;

    public MainMenuClass() {

        arProp = new ArrayList<>();
        PropertyDA.getAll();

        miaddProp = new JMenuItem("Add Selling Property");
        midisplay = new JMenuItem("View Properties Sold");
        misearch = new JMenuItem("Search Property Sold By Ref");
        miupdate = new JMenuItem("Update Agent Name");
        micount = new JMenuItem("CountNo Of Townhouses Sold");
        midelete = new JMenuItem("Cancel Property from Sold List");
        miexit = new JMenuItem("Exit Application");

        mifile = new JMenu("File");
        miprop = new JMenu("Properties");

        mifile.add(misearch);
        mifile.add(miupdate);
        mifile.add(micount);
        mifile.add(midelete);
        mifile.add(miexit);

        miprop.add(miaddProp);
        miprop.add(midisplay);

        JMenuBar jmb = new JMenuBar();

        jmb.add(mifile);
        jmb.add(miprop);

        setJMenuBar(jmb);

        taView.setEditable(false);

        Container scrn = getContentPane();
        scrn.setLayout(new BorderLayout());
        scrn.add(taView, BorderLayout.CENTER);

        taView.setVisible(false);

        miaddProp.addActionListener(new miAddPropEvent());
        midisplay.addActionListener(new miDisplayEvent());
        misearch.addActionListener(new miSearchEvent());
        miupdate.addActionListener(new miUpdateEvent());
        micount.addActionListener(new miCountEvent());
        midelete.addActionListener(new miDeleteEvent());
        miexit.addActionListener(new miExitEvent());

        try {
            PropertyClass.Initialase(); //call pd method
        } catch (DataStorageException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }

    }

    private class miAddPropEvent implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            AddSellingProperty frm = new AddSellingProperty(arProp);
            frm.setVisible(true);
            frm.setTitle("ADD SELLING PROPERTY FORM");
            frm.setSize(400, 400);
            frm.setResizable(false);
            frm.setVisible(true);
        }
    }

    private class miDisplayEvent implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            taView.setVisible(true);

            arProp = PropertyClass.getAll();

            taView.setText("");
            taView.append("No of Loaded data: " + arProp.size() + "\n");
            taView.append("Cust" + "\t"+ "PRefNo"+ "\t"  + "PropType" + "\t"  + "Area" + "\t"+ "SellPrice" + "\t"
                    + "DepositAmt" + "\t" + "LoanAmt" + "\t" + "MonthlyInstal" + "\t"
                    + "TotPayment" + "\t" + "TotInterest" + "\t"+ "agentName" + "\t" + "Agency" + "\t" + "\n");

            for (int i = 0; i < arProp.size(); i++) {
                taView.append(arProp.get(i).toString() + "\n");
            }

        }
    }

    private class miSearchEvent implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            try {
                String searchPropSold = JOptionPane.showInputDialog("Enter Property ref No to search");
                PropertyClass prop = null;
                prop = PropertyClass.FindSoldProp(searchPropSold);//call pd method
                JOptionPane.showMessageDialog(null, prop);
            } catch (NotFoundException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }

        }
    }

    private class miUpdateEvent implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

         
 try {

            String searchRefNo = JOptionPane.showInputDialog("Enter Property ref No to be searched");

            PropertyClass prop = null;

            prop = PropertyClass.FindSoldProp(searchRefNo);

            String getNewAgent = JOptionPane.showInputDialog("Enter new agent");

            prop.setAgentName(getNewAgent);

            PropertyClass.UpdateAgentName(prop, getNewAgent);

            JOptionPane.showMessageDialog(null, "Agent name updated successfully!");

        } catch (NotFoundException ex) {

            JOptionPane.showMessageDialog(null, ex.getMessage());

        }

    }

        }

    

    private static class miCountEvent implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            //call PD method to count  
            int cntNoOfTownHoses = PropertyClass.countTownhouses();

            JOptionPane.showMessageDialog(null, "Number of TownHouses: " + cntNoOfTownHoses);
        }
    }

    private static class miDeleteEvent implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            try {
                String searchRefNo = JOptionPane.showInputDialog("Enter Property ref No to be searched");
                PropertyClass prop = null;
                prop = PropertyClass.FindSoldProp(searchRefNo);
                prop.DeleteSoldProp(prop);

            } catch (NotFoundException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());

            }

        }
    }

    private class miExitEvent implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            try {

                int resp;

                resp = JOptionPane.showConfirmDialog(null, "Do you want to exit?", "Confirm", JOptionPane.YES_NO_OPTION);

                if (resp == JOptionPane.YES_OPTION) {

                    dispose();
                    System.exit(0);

                } else {
                    // set focus to menu property
                    miprop.requestFocus();
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }

        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        MainMenuClass frm = new MainMenuClass();
        frm.setVisible(true);
        frm.setTitle("MAIN MENU SCREEN BY THATO");
        frm.setSize(1100, 900);
        frm.setDefaultCloseOperation(EXIT_ON_CLOSE);

    }

}
