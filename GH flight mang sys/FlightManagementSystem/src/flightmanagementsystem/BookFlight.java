package flightmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.util.*;


public class BookFlight extends JFrame implements ActionListener{
    JTextField tfaadhar;
    JLabel tfname,tfnationality,tfaddress,labelgender,labelfcode,labelfname;
    JButton bookflight,fetchButton,flight;
    Choice source , destination;
    JDateChooser dcdate;
       
      public BookFlight(){
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("BOOK FLIGHT");
        heading.setBounds(420,20,500,35);
        heading.setFont(new Font ("ALGERIAN",Font.BOLD , 32));
        heading.setForeground(Color.BLUE);
        add(heading);
        
        JLabel lblaadhar = new JLabel("AADHAR NO");
        lblaadhar.setBounds(60,80,150,25);
        lblaadhar.setFont(new Font ("Time New Roman",Font.BOLD , 18));
        add(lblaadhar);
        
        tfaadhar = new JTextField();
        tfaadhar.setBounds(220,80,150,25);
        add(tfaadhar);
        
        fetchButton = new JButton("FETCH USER");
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
        
        JLabel lblnationality = new JLabel("NATIONALITY");
        lblnationality.setBounds(60,180,150,25);
        lblnationality.setFont(new Font ("Time New Roman",Font.BOLD , 18));
        add(lblnationality);
        
        tfnationality = new JLabel();
        tfnationality.setBounds(220,180,160,25);
        add(tfnationality);
       
        
        JLabel lbladdress = new JLabel("ADDRESS");
        lbladdress.setBounds(60,230,150,25);
        lbladdress.setFont(new Font ("Time New Roman",Font.BOLD , 18));
        add(lbladdress);
        
        tfaddress = new JLabel();
        tfaddress.setBounds(220,230,160,25);
        add(tfaddress);
        
        JLabel lblgender = new JLabel("GENDER");
        lblgender.setBounds(60,280,150,25);
        lblgender.setFont(new Font ("Time New Roman",Font.BOLD , 18));
        add(lblgender);
        
        labelgender = new JLabel("GENDER");
        labelgender.setBounds(220,280,150,25);
        add(labelgender);
        
        JLabel lblsource = new JLabel("SOURCE");
        lblsource.setBounds(60,330,150,25);
        lblsource.setFont(new Font ("Time New Roman",Font.BOLD , 18));
        add(lblsource);
        
        source = new Choice();
        source.setBounds(220,330,150,25);
        add(source);

        JLabel lbldest = new JLabel("DESTINATION");
        lbldest.setBounds(60,380,150,25);
        lbldest.setFont(new Font ("Time New Roman",Font.BOLD , 18));
        add(lbldest);
 
        destination = new Choice();
        destination.setBounds(220,380,150,25);
        add(destination);
        
        try {
           Conn c = new Conn();
           String query = "select * from flight";
           ResultSet rs = c.s.executeQuery(query);
          
           while (rs.next()) {
               source.add(rs.getString("source"));
               destination.add(rs.getString("destination"));
           }
        }catch (Exception e) {
            e.printStackTrace();
        }
        
        
        flight = new JButton("FETCH FLIGHT^");
        flight.setBackground(Color.DARK_GRAY);
        flight.setForeground(Color.WHITE);
        flight.setBounds(380,380,120,25);
        flight.setFont(new Font ("Time New Roman",Font.BOLD , 12));
        flight.addActionListener(this);
        add(flight);
        
        
        JLabel lblfname = new JLabel("FLIGHT NAME");
        lblfname.setBounds(60,430,150,25);
        lblfname.setFont(new Font ("Time New Roman",Font.BOLD , 18));
        add(lblfname);
        
        labelfname = new JLabel();
        labelfname.setBounds(220,430,160,25);
        add(labelfname);
        
        JLabel lblfcode = new JLabel("FLIGHT CODE");
        lblfcode.setBounds(60,480,150,25);
        lblfcode.setFont(new Font ("Time New Roman",Font.BOLD , 18));
        add(lblfcode);
        
        labelfcode = new JLabel();
        labelfcode.setBounds(220,480,160,25);
        add(labelfcode);
        
        JLabel lbldate = new JLabel("DATE OF TRAVEL");
        lbldate.setBounds(60,530,150,25);
        lbldate.setFont(new Font ("Time New Roman",Font.BOLD , 18));
        add(lbldate);
        
        
        dcdate = new JDateChooser();
        dcdate.setBounds(220,530,160,25);
        add(dcdate);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("flightmanagementsystem/icons/details.jpg"));
        Image i2 = i1.getImage().getScaledInstance(450, 320,Image.SCALE_DEFAULT);
        ImageIcon image = new ImageIcon(i2);
        JLabel lblimage = new JLabel(image);
        lblimage.setBounds(550,80,500,410);
        add(lblimage);
        
        bookflight = new JButton("BOOK FLIGHT");
        bookflight.setBackground(Color.DARK_GRAY);
        bookflight.setForeground(Color.WHITE);
        bookflight.setBounds(220,580,150,25);
        bookflight.setFont(new Font ("Time New Roman",Font.BOLD , 14));
        bookflight.addActionListener(this);
        add(bookflight);
        
        
          setSize(1100,700);
          setLocation(200,50);
          setVisible(true);
      }
    
      public void actionPerformed(ActionEvent ae) {
            if (ae.getSource() == fetchButton) {
            String aadhar = tfaadhar.getText();
            try {
               Conn conn = new Conn();
               String query = "select * from passenger where aadhar = '"+aadhar+"' ";
               ResultSet rs = conn.s.executeQuery(query);
               
               if(rs.next()) {
                   tfname.setText(rs.getString("name"));
                   tfnationality.setText(rs.getString("nationality"));
                   labelgender.setText(rs.getString("gender"));
                   tfaddress.setText(rs.getString("address"));
               }else {
                   JOptionPane.showMessageDialog(null,"PLEASE ENTER ENTER CORRECT AADHAR");
               }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }else if (ae.getSource() == flight) {
            String src = source.getSelectedItem();
            String dest = destination.getSelectedItem();
            
            try {
               Conn conn = new Conn();
               String query = "select * from flight where source = '"+src+"' and destination = '"+dest+"'";
               ResultSet rs = conn.s.executeQuery(query);
               
               if(rs.next()) {
                   labelfname.setText(rs.getString("f_name"));
                   labelfcode.setText(rs.getString("f_code"));
               }else {
                   JOptionPane.showMessageDialog(null,"NO FLIGHT FOUND");
               }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }else{
             Random random = new Random();
             String aadhar = tfaadhar.getText();
             String name = tfname.getText();
             String nationality = tfnationality.getText();
             String flightname = labelfname.getText();
             String flightcode = labelfcode.getText();
             String src =  source.getSelectedItem();
             String dest = destination.getSelectedItem();
             String ddate = ((JTextField)dcdate.getDateEditor().getUiComponent()).getText();
       
             try {
               Conn conn = new Conn();
               String query = "insert into reservation values ('PNR-"+random.nextInt(1000000)+"', 'TIC-"+random.nextInt(1000)+"', '"+aadhar+"','"+name+"','"+nationality+"','"+flightname+"','"+flightcode+"','"+src+"','"+dest+"','"+ddate+"')";
                conn.s.executeUpdate(query);
               
              
                   JOptionPane.showMessageDialog(null,"TICKET BOOKED SUCCESSFULLY");
                   setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            
        }
        }
      }
 
   
          
 public static void main(String[] args) {
       new BookFlight();
     }
}