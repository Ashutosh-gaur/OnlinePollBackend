package com.poll.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.poll.entities.OptionEntity;
import com.poll.entities.Poll;
import com.poll.entities.repository.PollRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PollService {

	@Autowired
	private PollRepository pollRepository;

	// Create Poll
	public Poll createPoll(Poll poll) {
		
		if(poll.getOptions().isEmpty()) {
			
			 throw new IllegalArgumentException("Option not found with id: ");
			
		}
		
		 for (OptionEntity option : poll.getOptions()) {
		        option.setPoll(poll);   // 👈 Important line
		    }
		return pollRepository.save(poll);
	}

	// Get All Polls
	public List<Poll> getAllPolls() {
		return pollRepository.findAll();
	}

	// Vote
	public Poll vote(Long pollId, Long optionId) {
		
		Optional<Poll> optionalPoll = pollRepository.findById(pollId);

	    if (optionalPoll.isEmpty()) {
	        throw new IllegalArgumentException("Poll not found with id: " + pollId);
	    }

	    Poll poll = optionalPoll.get();
	    boolean optionFound = false;

	    for (OptionEntity option : poll.getOptions()) {
	        if (option.getId().equals(optionId)) {
	            option.setVotes(option.getVotes() + 1);
	            optionFound = true;
	            break;
	        }
	    }

	    if (!optionFound) {
	        throw new IllegalArgumentException("Option " + optionId + " not found in poll " + pollId);
	    }

	    return pollRepository.save(poll);
	}
}
