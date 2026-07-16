package com.odyssey.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.odyssey.model.Ticket;
public interface TicketRepository extends JpaRepository<Ticket, String>{

}