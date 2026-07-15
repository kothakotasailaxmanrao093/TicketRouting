package com.odyssey.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.odyssey.model.Ticket;
@Repository
public interface TicketRepository extends JpaRepository<Ticket, String>{

}