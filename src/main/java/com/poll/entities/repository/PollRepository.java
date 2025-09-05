package com.poll.entities.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.poll.entities.Poll;

public interface PollRepository extends JpaRepository<Poll,Long> {

}
