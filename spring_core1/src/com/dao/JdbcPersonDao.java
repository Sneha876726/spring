package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository("pdao")
public class JdbcPersonDao implements PersonDAO{
	@Autowired
	private DataSource ds;

	@Override
	public boolean create(Person p) {
		try {
		Connection conn=ds.getConnection();
		PreparedStatement prp=conn.prepareStatement("insert into person values(?,?)");
		
		prp.setInt(1, p.getId());
		prp.setString(2, p.getName());
		
		int row=prp.executeUpdate();
		if (row>0)
			return true;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public Person retrieve(int id) {
		 Person p = null;

	        try {
	        	Connection conn = ds.getConnection();
	             PreparedStatement prp =
	                     conn.prepareStatement("SELECT * FROM person WHERE id=?") ;

	            prp.setInt(1, id);   // ✅ important

	            ResultSet rs = prp.executeQuery();

	            if (rs.next()) {
	                p = new Person();
	                p.setId(rs.getInt("id"));
	                p.setName(rs.getString("name"));
	            	
	            	
	            }
	        

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return p;
	}

	@Override
	public List<Person> list() {
		// TODO Auto-generated method stub
		return null;
	} 
	}