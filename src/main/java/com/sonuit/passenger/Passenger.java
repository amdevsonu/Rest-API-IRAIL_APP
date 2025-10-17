package com.sonuit.passenger;

import lombok.Data;

@Data //the @Data annotation is used to generate getters & setters, toString, equals() and hashcode() methods internally
public class Passenger {
	private String first_name;
	private String last_name;
	private String date_of_journey;
	private String from;
	private String to;
	private String train_no;
}
 