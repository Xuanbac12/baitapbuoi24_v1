package entity;

import java.time.LocalDate;

public class Job {
   private int id;
   private String name;
   private java.sql.Date startDate;
   private java.sql.Date endDate;

public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public java.sql.Date getStartDate() {
	return startDate;
}
public void setStartDate(java.sql.Date startDate) {
	this.startDate = startDate;
}
public java.sql.Date getEndDate() {
	return endDate;
}
public void setEndDate(java.sql.Date endDate) {
	this.endDate = endDate;
}


   
   
}
