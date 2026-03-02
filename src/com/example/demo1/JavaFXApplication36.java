/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package com.example.demo1;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
//import javafxapplication36.Account;
//import javafxapplication36.Bank;
//import javafxapplication36.Customer1;

/**
 *
 * @author user
 */
public class JavaFXApplication36 extends Application {
    
     Connection conn = null;
    PreparedStatement pst = null;
    ResultSet res = null;
    ObservableList<CUSTOMER> data;
    TableView<CUSTOMER> table ;
    ObservableList<EMPLOYEE> dataa;
    TableView<EMPLOYEE> tablee ;
    
    @Override
    public void start(Stage primaryStage) {
       
        
        table = new TableView();
        
         TableColumn<CUSTOMER, Integer> c1 = new TableColumn<>("ID");
        c1.setMinWidth(100);
        
         c1.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<CUSTOMER, String> c2 = new TableColumn<>("name");
        c2.setMinWidth(100);
        c2.setCellValueFactory(new PropertyValueFactory<>("n"));

        
  
        TableColumn<CUSTOMER, String> c3 = new TableColumn<>("number");
        c3.setMinWidth(100);
        c3.setCellValueFactory(new PropertyValueFactory<>("num"));

        TableColumn<CUSTOMER, Double> c4 = new TableColumn<>("balance");
        c4.setMinWidth(100);
        c4.setCellValueFactory(new PropertyValueFactory<>("balance"));
       
        
        
        table.getColumns().addAll(c1, c2, c3, c4);
        show();
        
        
        
        
        
        Label ac = new Label("signin");
        Button cu = new Button("Customer");
        Button em = new Button("Employee");
        
        GridPane g = new GridPane();
//            g.add(ac, 0, 0, 4, 1);
            g.add(cu, 0, 1);
            g.add(em, 0, 2);
            g.setAlignment(Pos.CENTER);
            g.setVgap(10);
            g.setHgap(10);   
            g.setPadding(new Insets(20, 20, 20, 20));
    Scene s1 = new Scene(g, 600, 600);
s1.getStylesheets().add((new File("C:\\Users\\user\\OneDrive\\Documents\\NetBeansProjects\\JavaFXApplication36\\src\\com\\example\\demo1\\Style.css")).toURI().toString());
        em.setId("b");
             
    
    
        Label l = new Label("Sign In");
        Label l1 = new Label("ID");
        Label l2 = new Label("password");
        TextField t1 = new TextField();
        TextField t2 = new TextField();
        Button sign = new Button("Sign In");
        Button back = new Button("Back");
        
        GridPane g1 = new GridPane();
        g1.add(l, 0, 0, 2, 1);
        g1.add(l1, 0, 1);
        g1.add(t1, 1, 1);
        g1.add(l2, 0, 2);
        g1.add(t2, 1, 2);
        g1.add(sign, 0, 3);
        g1.add(back, 1, 3);
        g1.setAlignment(Pos.CENTER);
        g1.setVgap(10);
        g1.setHgap(10);
        g1.setPadding(new Insets(20, 20, 20, 20));
    
    Scene s2 = new Scene(g1, 600, 600);
s2.getStylesheets().add((new File("C:\\Users\\user\\OneDrive\\Documents\\NetBeansProjects\\JavaFXApplication36\\src\\com\\example\\demo1\\Style.css")).toURI().toString());
        back.setId("a");
    
        Label ll = new Label("Sign In");
        Label ll1 = new Label("ID");
        Label ll2 = new Label("password");
        TextField tt1 = new TextField();
        TextField tt2 = new TextField();
        Button sign1 = new Button("Sign In");
        Button back1 = new Button("Back");
        
        GridPane g2 = new GridPane();
        g2.add(ll, 0, 0, 2, 1);
        g2.add(ll1, 0, 1);
        g2.add(tt1, 1, 1);
        g2.add(ll2, 0, 2);
        g2.add(tt2, 1, 2);
        g2.add(sign1, 0, 3);
        g2.add(back1, 1, 3);
        g2.setAlignment(Pos.CENTER);
        g2.setVgap(10);
        g2.setHgap(10);
        g2.setPadding(new Insets(20, 20, 20, 20));
    
    Scene s3 = new Scene(g2, 600, 600);
s3.getStylesheets().add((new File("C:\\Users\\user\\OneDrive\\Documents\\NetBeansProjects\\JavaFXApplication36\\src\\com\\example\\demo1\\Style.css")).toURI().toString());
    back1.setId("a");
       
        Label add = new Label("creat customer account");
        Label lid = new Label("id");
        Label ln = new Label("name");
        Label lpass = new Label("password");
        Label lnum = new Label("phone number");
        Label lbala = new Label("balance");
        TextField tid = new TextField();
        TextField tn = new TextField();
        TextField tbala = new TextField();
        TextField tpass = new TextField();
        TextField tnum = new TextField();
        Button b1 = new Button("creat");
        Button b2 = new Button("clear");
          
        
        GridPane g3 = new GridPane();
        g3.add(add, 0, 0, 2, 1);
        g3.add(lid, 0, 1);
        g3.add(tid, 1, 1);
        g3.add(ln, 0, 2);
        g3.add(tn, 1, 2);
        g3.add(lpass, 0, 3);
        g3.add(tpass, 1, 3);
        g3.add(lnum, 0, 4);
        g3.add(tnum, 1, 4);
        g3.add(lbala, 0, 5);
        g3.add(tbala, 1, 5);
        g3.add(b1, 0, 6);
        g3.add(b2, 1, 6);
        g3.setVgap(10);
        g3.setHgap(10);
        g3.setPadding(new Insets(20, 20, 20, 20));
        
        
        Label lll = new Label("update Phone number");
        Label l12 = new Label("id");
        Label l14 = new Label("password");
        Label l13 = new Label("Phone number");
        TextField t12 = new TextField();
        TextField t13 = new TextField();
        TextField t14 = new TextField();
        Button b4 = new Button("update");
        
        
        GridPane g4 = new GridPane();
        g4.add(lll, 0, 0, 2, 1);
        g4.add(l12, 0, 1);
        g4.add(t12, 1, 1);
        g4.add(l14, 0, 2);
        g4.add(t14, 1, 2);
        g4.add(l13, 0, 3);
        g4.add(t13, 1, 3);
        g4.add(b4, 0, 4);
        g4.setVgap(10);
        g4.setHgap(10);
        g4.setPadding(new Insets(20, 20, 20, 20));
        
        
        
        
        Label l1ll = new Label("update password");
        Label l112 = new Label("id");
        Label l114 = new Label("old password");
        Label l113 = new Label("new password");
        TextField t112 = new TextField();
        TextField t113 = new TextField();
        TextField t114 = new TextField();
        Button b14 = new Button("update");
        
        
        GridPane g5 = new GridPane();
        g5.add(l1ll, 0, 0, 2, 1);
        g5.add(l112, 0, 1);
        g5.add(t112, 1, 1);
        g5.add(l114, 0, 2);
        g5.add(t114, 1, 2);
        g5.add(l113, 0, 3);
        g5.add(t113, 1, 3);
        g5.add(b14, 0, 4);
        g5.setVgap(10);
        g5.setHgap(10);
        g5.setPadding(new Insets(20, 20, 20, 20));
        
        
        Label pro = new Label("Profile:");
            Label nameLabel = new Label();
            Label idlLabel = new Label();      
            Label numbLabel = new Label();    
            Label bala = new Label();
            Button logoutBtn = new Button("Logout");

           GridPane g6 = new GridPane();
           g6.add(pro, 0, 0, 2, 1);
           g6.add(nameLabel, 2, 1);
           g6.add(idlLabel, 2, 2);
           g6.add(numbLabel, 2, 3);
           g6.add(bala, 2, 4);
           g6.add(logoutBtn, 2, 6);
           g6.setAlignment(Pos.CENTER);
           g6.setVgap(20);
           g6.setHgap(20);
           Scene s5 = new Scene(g6, 600, 600);
s5.getStylesheets().add((new File("C:\\Users\\user\\OneDrive\\Documents\\NetBeansProjects\\JavaFXApplication36\\src\\com\\example\\demo1\\Style.css")).toURI().toString());
            
            b2.setId("a");
            logoutBtn.setId("d");

            logoutBtn.setOnAction(e -> {
                primaryStage.setScene(s1);
                primaryStage.setTitle("Bank");
            });

GridPane g7 = new GridPane();

Button logoutBtn1 = new Button("Logout");
g7.add(logoutBtn1, 0, 0);
        
        logoutBtn1.setOnAction(e -> {
                primaryStage.setScene(s1);
                primaryStage.setTitle("Bank");
            });
        
    VBox v = new VBox(g5,g4 ,g7);
     FlowPane f1 = new FlowPane(g3 ,table ,v);
     

    Scene s4 = new Scene(f1, 1300, 600);
    s4.getStylesheets().add((new File("C:\\Users\\user\\OneDrive\\Documents\\NetBeansProjects\\JavaFXApplication36\\src\\com\\example\\demo1\\Style.css")).toURI().toString());
    logoutBtn1.setId("d");
    
    cu.setOnAction(e -> {
            primaryStage.setScene(s2);
            primaryStage.setTitle("customer sign in");
        });
    
    
    em.setOnAction(e -> {
            primaryStage.setScene(s3);
            primaryStage.setTitle("employee sign in");
        });
    
    
    
    back.setOnAction(e -> {
            primaryStage.setScene(s1);
            primaryStage.setTitle("Bank");
            t1.clear();
            t2.clear();
        });
    
    back1.setOnAction(e -> {
            primaryStage.setScene(s1);
            primaryStage.setTitle("Bank");
            tt1.clear();
            tt2.clear();
        });
    



            



                sign.setOnAction(event -> {
    String id = t1.getText();
    String password = t2.getText();
            t1.clear();
            t2.clear();
    String sql = "SELECT * FROM CUSTOMER WHERE id = ? AND password = ?";
    conn = dbConn.DBConnection();
            
    try {
        pst = conn.prepareStatement(sql);
        pst.setString(1, id);
        pst.setString(2, password);
        res = pst.executeQuery();

        if (res.next()) {
            
            String name = res.getString("n");      
            int accountId = res.getInt("id");      
            String numb = res.getString("num");
            double bal = res.getDouble("balance");
            
            nameLabel.setText("Name:   " + name);
            idlLabel.setText("Account ID:   " + accountId); 
            numbLabel.setText("Number:   " + numb);    
            bala.setText("balace: " + bal+"$");
            
            
            primaryStage.setScene(s5);
            primaryStage.setTitle("profile");
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Invalid ID or password.");
            alert.showAndWait();
        }

        pst.close();
        conn.close();
    } catch (Exception ex) {
        System.out.println(ex.toString());
    }
});

                
                
                sign1.setOnAction(event -> {
    String id = tt1.getText();
    String password = tt2.getText();
            tt1.clear();
            tt2.clear();
    String sql = "SELECT * FROM EMPLOYEE WHERE id = ? AND password = ?";
    conn = dbConn.DBConnection();

    try {
        pst = conn.prepareStatement(sql);
        pst.setString(1, id);
        pst.setString(2, password);
        res = pst.executeQuery();

        if (res.next()) {
            primaryStage.setTitle("employee");
           primaryStage.setScene(s4);
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Invalid ID or password.");
            alert.showAndWait();
        }

        pst.close();
        conn.close();
    } catch (Exception ex) {
        System.out.println(ex.toString());
    }
});
                
                
//                || tbala.getText().isEmpty()
                b1.setOnAction((event) -> {
                   
                if (tid.getText().isEmpty() || tn.getText().isEmpty()  || tpass.getText().isEmpty() || tnum.getText().isEmpty()) {
                // alert erroe sign up
                
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Please fill in all fields.");
                alert.showAndWait();
                                
                } else {
                
           String id = tid.getText();
           String n = tn.getText();
           String password = tpass.getText();
           String num = tnum.getText();
           String balance = tbala.getText();
        
           
           if (!num.matches("\\d+")||num.length()!=11) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText(null);
            alert.setContentText("Enter valid Number.");
            alert.showAndWait();
            return; 
        }

           
           String sql = "Insert into CUSTOMER (id,n,password,balance,num) Values (?,?,?,?,?)";
           conn = dbConn.DBConnection();
            try {
                pst = conn.prepareStatement(sql);
                pst.setString(1, tid.getText());
                pst.setString(2, tn.getText());
                pst.setString(3, tpass.getText());
                pst.setString(5, tnum.getText());
                pst.setString(4, tbala.getText());
                
                int i = pst.executeUpdate();
                conn.close();
                pst.close();
                show();
            } catch (SQLException ex) {
                Logger.getLogger(JavaFXApplication36.class.getName()).log(Level.SEVERE, null, ex);
            }
                }
            
        });

                
                
                b2.setOnAction((event) -> {
            
            tid.clear();
            tn.clear();
            tpass.clear();
            tbala.clear();
            tnum.clear();
            
        });
                
                
                
                
                
                b4.setOnAction((event) -> {
           String id = t12.getText();
           String num = t13.getText();
           String password = t14.getText();
          
           
           if (!num.matches("\\d+")||num.length()!=11) {  
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Invalid Input");
        alert.setHeaderText(null);
        alert.setContentText("Enter valid Number.");
        alert.showAndWait();
            
        return; 
    } 
           
            String sql = "UPDATE CUSTOMER SET num = ? WHERE id = ? AND password = ?";
            
            conn = dbConn.DBConnection();
                    
            try {
                pst = conn.prepareStatement(sql);
                
                pst.setString(1, num);
                 pst.setString(2, id);
                 pst.setString(3, password);
                int i = pst.executeUpdate();
                if (i > 0) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("success");
            alert.setHeaderText(null);
            alert.setContentText("phone number has been renwed successfully.");
            alert.showAndWait();
                    
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Invalid ID or password.");
            alert.showAndWait();

        }
                conn.close();
                pst.close();
                show();
            } catch (SQLException ex) {
                Logger.getLogger(JavaFXApplication36.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        });
                
                b14.setOnAction((event) -> {
           String id = t112.getText();
           String newpassword = t113.getText();
           String oldpassword = t114.getText();
           
            
            String sql = "UPDATE CUSTOMER SET password = ? WHERE id = ? AND password = ?";
            
            conn = dbConn.DBConnection();
            try {
                pst = conn.prepareStatement(sql);
                
                pst.setString(1, newpassword);
                 pst.setString(2, id);
                 pst.setString(3, oldpassword);
                int i = pst.executeUpdate();
                if (i > 0) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("success");
            alert.setHeaderText(null);
            alert.setContentText("the password has been renwed successfully.");
            alert.showAndWait();

        } else {
                    
                    
                    
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Invalid ID or password.");
            alert.showAndWait();

        }
                conn.close();
                pst.close();
                show();
            } catch (SQLException ex) {
                Logger.getLogger(JavaFXApplication36.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        });
                
           
    
    
       
    
    
        primaryStage.setTitle("Bank");
        primaryStage.setScene(s1);
        primaryStage.show();
    
    }
    private void show() {
        data = FXCollections.observableArrayList();
        conn = dbConn.DBConnection();

        try {
            pst = conn.prepareStatement("SELECT * FROM CUSTOMER");
            res = pst.executeQuery();

            while (res.next()) {
                data.add(new CUSTOMER(res.getInt(1), res.getString(2), res.getInt(3) ,res.getInt(4) ,res.getString(5)));
            }
            table.setItems(data);
            pst.close();
            conn.close();
        } catch (Exception e) {
            System.out.println(e.toString());
        }
    } 
    
    
        private void show1() {
        dataa = FXCollections.observableArrayList();
        conn = dbConn.DBConnection();

        try {
            pst = conn.prepareStatement("SELECT * FROM EMPLOYEE");
            res = pst.executeQuery();

            while (res.next()) {
                dataa.add(new EMPLOYEE(res.getInt(1), res.getString(2), res.getInt(3) ,res.getInt(4)));
            }
            tablee.setItems(dataa);
            pst.close();
            conn.close();
        } catch (Exception e) {
            System.out.println(e.toString());
        }
    } 

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
         Account a1 = new PersonalAccount(1234, 100, "Youssef");
        CUSTOMER c1 = new CUSTOMER(9, "Youssef",123,900, "012");
        Account a2 = new BusinessAccount(5678, 500, "ABC Corp.");
        CUSTOMER c2 = new CUSTOMER(8, "fakhry",123,5000, "012");
        c1.addAccount(a1);
        c2.addAccount(a2);
        Bank b1 = new Bank();
        b1.addCustomer(c1);
        b1.addCustomer(c2);
        System.out.println(c1.getTotalBalance());
        System.out.println(c2.getTotalBalance());
        b1.displayAllCustomers();
        System.out.println(b1.searchCustomer("Youssef"));
        b1.sortCustomer();
        b1.displayAllCustomers();

//public CUSTOMER(int id, String n, int password, double balance, String num) {
    

    }
}
    
    













