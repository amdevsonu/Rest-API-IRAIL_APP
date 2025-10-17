package com.sonuit.ticket;

import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@Data  //the @Data annotation is used to generate getters & setters, toString, equals() and hashcode() methods internally
@XmlRootElement
public class Ticket {
	private Integer ticket_id;
	private String from;
	private String to;
	private String train_no;
	private String tkt_price;
	private String tkt_status;
}
