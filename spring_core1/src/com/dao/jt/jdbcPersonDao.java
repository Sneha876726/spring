package com.dao.jt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.dao.Person;
import com.dao.PersonDAO;

@Repository("tem")

public class jdbcPersonDao implements PersonDAO{
	@Autowired
	private JdbcTemplate jt;
	//private DataSource ds;
	

	@Override
	public int create(Person p) {
		// TODO Auto-generated method stub
		return jt.update("insert into person values(?,?)",p.getId(),p.getName());
	}

	@Override
	public Person retrieve(int id) {
		// TODO Auto-generated method stub
		Person p=jt.queryForObject("select * from person where id=?",BeanPropertyRowMapper.newInstance(Person.class),id );
		return p;
		
	}
	
	 @Override
	    public List<Person> list() {
	        return jt.query(
	            "select * from person",
	            BeanPropertyRowMapper.newInstance(Person.class)
	        );
}
}

	