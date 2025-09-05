package org.booleanuk.demo.model.repository;

import org.booleanuk.demo.model.jpa.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Integer> {
    List<Message> findByUserId(int userId);

    @Query("SELECT m FROM Message m WHERE m.targetUserId IS NULL OR m.targetUserId = :userId ORDER BY m.date DESC")
    List<Message> findForUserOrBroadcast(@Param("userId") int userId);
}
