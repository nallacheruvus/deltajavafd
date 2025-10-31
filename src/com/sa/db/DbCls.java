package com.sa.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.sa.recs.Dish;

public class DbCls {
	static Connection conn = null;

	static {
		try {
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/deltajavaoct", "root", "admin");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public List<Dish> retDishes(){
		List<Dish> dl=new ArrayList<Dish>();
		try {
			//PreparedStatement ps=conn.prepareStatement("select * from dish");
			//ResultSet rs=ps.executeQuery();
			Statement st=conn.createStatement();
			ResultSet rs=st.executeQuery("select * from dish");
			while(rs.next()) {
//				System.out.println(rs.getInt(3));
				var r=new Dish(rs.getInt(1), rs.getString(2), rs.getBoolean(3),rs.getInt(4));
				dl.add(r);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
//		System.out.println(dl);
		return dl;
	}
	
}
