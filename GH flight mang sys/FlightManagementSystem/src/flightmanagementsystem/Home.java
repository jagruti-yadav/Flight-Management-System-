package flightmanagementsystem;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class Home extends JFrame implements ActionListener{
    
    public Home() {
      setLayout(null);
      ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("flightmanagementsystem/icons/front.jpg"));
      JLabel image = new JLabel(i1);
      image.setBounds(0,0,1600,800);
      add (image);
       
      JLabel heading = new JLabel ("AIR INDIA WELCOMES YOU ");
      heading.setBounds(400,50,2000,50);
      heading.setForeground(Color.BLACK);
      heading.setFont(new Font("ALGERIAN",Font.BOLD,62));
      image.add(heading);
      
      JMenuBar menubar = new JMenuBar ();
      setJMenuBar(menubar);
      
      JMenu details = new JMenu("DETAILS");
      details.setFont(new Font ("Time new Roman",Font.BOLD , 18));
      menubar.add(details);
      
      JMenuItem flightDetails = new JMenuItem("FLIGHT DETAILS");
      flightDetails.setFont(new Font ("Time new Roman",Font.BOLD , 16));
      flightDetails.addActionListener(this);
      details.add(flightDetails);
    
      JMenuItem customerDetails = new JMenuItem("ADD CUSTOMER DETAILS");
      customerDetails.setFont(new Font ("Time new Roman",Font.BOLD , 16));
      customerDetails.addActionListener(this);
      details.add(customerDetails);
      
      JMenuItem bookflight = new JMenuItem("BOOK FLIGHT");
      bookflight.setFont(new Font ("Time new Roman",Font.BOLD , 16)); 
      bookflight.addActionListener(this);
      details.add(bookflight);
      
      JMenuItem journeydetails = new JMenuItem("JOURNEY DETAILS");
      journeydetails.setFont(new Font ("Time new Roman",Font.BOLD , 16));
      journeydetails.addActionListener(this);
      details.add(journeydetails);
      
      JMenuItem ticketcancellation = new JMenuItem("TICKET CANCELLATION");
      ticketcancellation.setFont(new Font ("Time new Roman",Font.BOLD , 16));
      ticketcancellation.addActionListener(this);
      details.add(ticketcancellation);
      
       
      JMenu ticket = new JMenu("TICKETS");
      ticket.setFont(new Font ("Time new Roman",Font.BOLD , 18));
      menubar.add(ticket);
      
      JMenuItem boardingPass = new JMenuItem("BOARDING PASS");
      boardingPass.setFont(new Font ("Time new Roman",Font.BOLD , 16));
      boardingPass.addActionListener(this);
      ticket.add(boardingPass);
     
      
      setExtendedState(JFrame.MAXIMIZED_BOTH);
      setVisible(true);
    }
  
    public void actionPerformed (ActionEvent ae) {
        String text = ae.getActionCommand();
        
        if(text.equals("ADD CUSTOMER DETAILS")) {
            new  AddCustomer();
        }else if (text.equals("FLIGHT DETAILS")){
            new FlightInfo();
        }else if (text.equals("BOOK FLIGHT")){
            new  BookFlight();
        }else if (text.equals("JOURNEY DETAILS")){
            new JourneyDetails();
        }else if (text.equals("TICKET CANCELLATION")){
            new  TicketCancellation();
        }else if (text.equals("BOARDING PASS")) {
            new BoardingPass();
        }
                
    }
    public static void main(String[] args) {
         new Home();
    }
}

