package flightmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;
import net.proteanit.sql.DbUtils;

public class JourneyDetails  extends JFrame implements ActionListener {
    JTable table;
    JTextField pnr;
    JButton show;
    
     public JourneyDetails(){
         
         getContentPane().setBackground(Color.WHITE);
         setLayout(null);
         
        JLabel heading = new JLabel("JOURNEY DETAILS");
        heading.setBounds(220,20,500,35);
        heading.setFont(new Font ("ALGERIAN",Font.BOLD , 32));
        heading.setForeground(Color.BLUE);
        add(heading);
        
         JLabel lblpnr = new JLabel ("PNR DETAILS");
         lblpnr.setBounds(50,65,100,25);
         lblpnr.setFont(new Font ("Time New Roman",Font.BOLD , 14));
         add(lblpnr);
         
         pnr = new JTextField();
         pnr.setBounds(160,65,120,25);
         pnr.setFont(new Font ("Time New Roman",Font.BOLD , 14));
         add(pnr);
         
         show = new JButton ("SHOW DETAILS");
         show.setBackground(Color.DARK_GRAY);
         show.setForeground(Color.WHITE);
         show.setBounds(290,65,170,25);
         show.setFont(new Font ("Time New Roman",Font.BOLD , 14));
         show.addActionListener(this);
         add(show);
         
         
         table = new JTable();
        
         JScrollPane jsp = new JScrollPane(table);
         jsp.setBounds(0,120,1000,180);
         jsp.setBackground(Color.GRAY);
         jsp.setFont(new Font ("Time New Roman",Font.BOLD , 18));
         add(jsp);
         
         setSize(800,600);
         setLocation(400,150);
         setVisible(true);
  
     }
    public void actionPerformed(ActionEvent ae){
        try {
            Conn conn = new Conn(); 
            
            ResultSet rs = conn.s.executeQuery("select * from reservation where PNR = '"+pnr.getText()+"' ");
            
            if (!rs.isBeforeFirst()){
                JOptionPane.showMessageDialog(null,"NO INFORMATION FOUND");
                return;
            }
            table.setModel(DbUtils.resultSetToTableModel(rs));
            
         }catch(Exception e){
             e.printStackTrace();
         }
    }     
     
    public static void main(String[] args){
            new JourneyDetails();
    }
}