package com.personapp;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

public class PersonDAO {
	 private JdbcTemplate jdbcTemplate;

	    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
	        this.jdbcTemplate = jdbcTemplate;
	    }

	    public void save(Person person) {
	        String sql = "INSERT INTO person (name, age, imagePath) VALUES (?, ?, ?)";
	        jdbcTemplate.update(sql, person.getName(), person.getAge(), person.getImagePath());
	    }

	    
	    public List<Person> getAllPersons() {
	        String sql = "SELECT * FROM person";
	        return jdbcTemplate.query(sql, (rs, rowNum) -> {
	            Person p = new Person();
	            p.setId(rs.getInt("id")); // lowercase "id" to match column name
	            p.setName(rs.getString("name"));
	            p.setAge(rs.getInt("age"));
	            p.setImagePath(rs.getString("imagePath")); // add this line
	            return p;
	        });
	    }

	    public Person getPersonById(int id) {
	        String sql = "SELECT * FROM person WHERE id = ?";
	        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
	            Person p = new Person();
	            p.setId(rs.getInt("id"));
	            p.setName(rs.getString("name"));
	            p.setAge(rs.getInt("age"));
	            p.setImagePath(rs.getString("imagePath")); // add this line
	            return p;
	        }, id);
	    }


	    // Update person
	    public void update(Person person) {
	        String sql = "UPDATE person SET name = ?, age = ?, imagePath = ? WHERE id = ?";
	        jdbcTemplate.update(sql, person.getName(), person.getAge(), person.getImagePath(), person.getId());
	    }


	    // Delete person
	    public void delete(int id) {
	        String sql = "DELETE FROM person WHERE id = ?";
	        jdbcTemplate.update(sql, id);
	    }

}
