package flightmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;


public class TicketCancellation extends JFrame implements ActionListener{
    JTextField tfpnr;
    JLabel tfname,cancellationno,lblfcode,lbldateoftravel;
    JButton fetchButton,flight;
    
      public TicketCancellation(){
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        Random random = new Random();
        
        JLabel heading = new JLabel("CANCELLATION");
        heading.setBounds(180,20,250,30);
        heading.setFont(new Font ("ALGERIAN",Font.BOLD , 32));
        heading.setForeground(Color.BLUE);
        add(heading);
         
        ImageIcon i1 =  new  ImageIcon(ClassLoader.getSystemResource("flightmanagementsystem/icons/cancel.jpg"));
        Image i2 = i1.getImage().getScaledInstance(250, 250,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(470,120,250,250);
        add(image);
        
        JLabel lblaadhar = new JLabel("PNR NO");
        lblaadhar.setBounds(60,80,150,25);
        lblaadhar.setFont(new Font ("Time New Roman",Font.BOLD , 18));
        add(lblaadhar);
        
        tfpnr = new JTextField();
        tfpnr.setBounds(220,80,150,25);
        add(tfpnr);
        
        fetchButton = new JButton("SHOW DETAILS");
        fetchButton.setBackground(Color.DARK_GRAY);
        fetchButton.setForeground(Color.WHITE);
        fetchButton.setBounds(380,80,120,25);
        fetchButton.setFont(new Font ("Time New Roman",Font.BOLD , 12));
        fetchButton.addActionListener(this);
        add(fetchButton);
        
        JLabel lblname = new JLabel("NAME");
        lblname.setBounds(60,130,150,25);
        lblname.setFont(new Font ("Time New Roman",Font.BOLD , 18));
        add(lblname);
        
        tfname = new JLabel();
        tfname.setBounds(220,130,150,25);
        add(tfname);
        
        JLabel lblnationality = new JLabel("CANCELLATION NO");
        lblnationality.setBounds(60,180,150,25);
        lblnationality.setFont(new Font ("Time New Roman",Font.BOLD , 12));
        add(lblnationality);
        
        cancellationno= new JLabel("" + random.nextInt(1000000));
        cancellationno.setBounds(220,180,160,25);
        add(cancellationno);
       
        
        JLabel lbladdress = new JLabel("FLIGHT CODE");
        lbladdress.setBounds(60,230,150,25);
        lbladdress.setFont(new Font ("Time New Roman",Font.BOLD , 16));
        add(lbladdress);
        
        lblfcode = new JLabel();
        lblfcode.setBounds(220,230,160,25);
        add(lblfcode);
        
        JLabel lblgender = new JLabel("DATE OF TRAVEL");
        lblgender.setBounds(60,280,150,25);
        lblgender.setFont(new Font ("Time New Roman",Font.BOLD , 14));
        add(lblgender);
        
        lbldateoftravel = new JLabel();
        lbldateoftravel.setBounds(220,280,150,25);
        add(lbldateoftravel);
        
        flight = new JButton("CANCEL");
        flight.setBackground(Color.DARK_GRAY);
        flight.setForeground(Color.WHITE);
        flight.setBounds(220,330,120,25);
        flight.setFont(new Font ("Time New Roman",Font.BOLD , 16));
        flight.addActionListener(this);
        add(flight);
       
          setSize(800,450);
          setLocation(350,150);
          setVisible(true);
      }
    
      public void actionPerformed(ActionEvent ae) {
            if (ae.getSource() == fetchButton) {
            String pnr = tfpnr.getText();
            try {
               Conn conn = new Conn();
               String query = "select * from reservation where PNR = '"+pnr+"' ";
               ResultSet rs = conn.s.executeQuery(query);
               
               if(rs.next()) {
                   tfname.setText(rs.getString("name"));
                   lblfcode.setText(rs.getString("flightcode"));
                   lbldateoftravel.setText(rs.getString("ddate"));
               
               }else {
                   JOptionPane.showMessageDialog(null,"PLEASE ENTER ENTER CORRECT PNR");
               }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }else if (ae.getSource() == flight) {
            String name = tfname.getText();
            String pnr = tfpnr.getText();
            String cancelno = cancellationno.getText();
            String fcode = lblfcode.getText();
            String date = lbldateoftravel.getText();
            
            try {
               Conn conn = new Conn();
               String query = "insert into cancel values ('"+pnr+"','"+name+"','"+cancelno+"','"+fcode+"','"+date+"')";
               conn.s.executeUpdate(query);
               conn.s.executeUpdate("delete from reservation  where PNR = '"+pnr+"'");
               
         
                JOptionPane.showMessageDialog(null,"TICKET CANCELLED");
                setVisible(false);
               
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
      }
 
   
          
 public static void main(String[] args) {
       new TicketCancellation();
     }
}

