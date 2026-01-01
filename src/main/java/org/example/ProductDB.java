package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDB {

    Connection conn = null;

    public ProductDB(){
        try {
            conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/candy","postgres","0000");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void save(Product p) {
     String query = "insert into Product (name,type,place,warranty) values (?,?,?,?)";
     try {
         PreparedStatement st = conn.prepareStatement(query);
         st.setString(1, p.getName());
         st.setString(2, p.getType());
         st.setString(3, p.getPlace());
         st.setInt(4, p.getWarranty());
         st.execute();
     }catch(SQLException e){
         throw new RuntimeException(e);
     }
    }

    public List<Product> getAll() {
        List<Product> products =new ArrayList<>();
        String query = "select name,type,place,warranty from Product";
        try {
            PreparedStatement st = conn.prepareStatement(query);
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                Product p = new Product();
                p.setName(rs.getString("name"));
                p.setType(rs.getString("type"));
                p.setPlace(rs.getString("place"));
                p.setWarranty(rs.getInt("warranty"));
                products.add(p);
            }

        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return products;


    }

    public Product getProduct(String productName) {
        String query = "select name,type,place,warranty from Product where name=?";
        try {
            PreparedStatement st = conn.prepareStatement(query);
            st.setString(1, productName);
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                Product p = new Product();
                p.setName(rs.getString("name"));
                p.setType(rs.getString("type"));
                p.setPlace(rs.getString("place"));
                p.setWarranty(rs.getInt("warranty"));
                return p;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }


    public List<Product> findProductsByWarranty(int year) {
        String  query = "select * from Product where warranty=?";
        List<Product> products =new ArrayList<>();
        try {
            PreparedStatement st = conn.prepareStatement(query);
            st.setInt(1, year);
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                Product p = new Product();
                p.setName(rs.getString("name"));
                p.setType(rs.getString("type"));
                p.setPlace(rs.getString("place"));
                p.setWarranty(rs.getInt("warranty"));
                products.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return products;

    }
}
