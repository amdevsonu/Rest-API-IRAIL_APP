package com.sonuit.rest;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
//RestAPI development
import com.sonuit.passenger.Passenger;
import com.sonuit.ticket.Ticket;
@RestController  //to represent the class as a rest controller
public class ErailRestController {
	private Map<Integer, Ticket> tickets = new HashMap<>();  //whatever the ticket booking those tkt storing into ticket map
	@PostMapping(
			value="/ticket", //the below method binded to this URL pattern
			consumes= {"application/xml", "application/json"}, //client can send passenger data in xml or json
			produces= {"application/xml", "application/json"}  //the rest api send or we get the ticket data in xml or json
			)
	public Ticket bookTicket(@RequestBody Passenger passenger) {  //use @RequestBody because to read the data from Body
		//logic to Book ticket
		Ticket t = new Ticket();
		
		Random r = new Random(); //every time generate a new ticketId
		int ticketId = r.nextInt();
		t.setTicket_id(ticketId); 
		t.setTkt_price("1450.00 INR");
		t.setTkt_status("Confirmed"); 
		t.setFrom(passenger.getFrom()); //get the data from passenger
		t.setTo(passenger.getTo());  //get the data from passenger
		t.setTrain_no(passenger.getTrain_no()); //get the data from passenger
		
		tickets.put(ticketId, t); //whatever the ticket booking those tkt storing into ticket map
		return t;                   //the ticketId i used as key to store the data in hashmap
	}
	@GetMapping(
			value="/ticket{ticketId}",
			consumes= {"application/xml", "application/json"} //client can send passenger data in xml or json
			)
	public Ticket getTicket(@PathVariable Integer ticketId) { //use @PathVariable because to read the data from URL
		if(tickets.containsKey(ticketId)) {
			return tickets.get(ticketId);
		}
		return null;
	}
}
