package com.poll.contorller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.poll.entities.Poll;
import com.poll.services.PollService;

import java.util.List;

@RestController
@RequestMapping("/api/polls")
public class PollController {

	@Autowired
	private PollService pollService;

	public PollController(PollService pollService) {
		this.pollService = pollService;
	}

	// Create Poll
	@PostMapping("/createPoll")
	public Poll createPoll(@RequestBody Poll poll) {
		
		
		return pollService.createPoll(poll);
	}

	// Get All Polls
	@GetMapping("/getPolls")
	public ResponseEntity<?> getAllPolls() {

		List<Poll> pollList = pollService.getAllPolls();

		if (pollList.isEmpty()) {

			return ResponseEntity.badRequest().body("Polls is not Available");
		}

		return new ResponseEntity<>(pollList, HttpStatus.OK);
	}

	// Vote
	@GetMapping("/{pollId}/vote/{optionId}")
	public ResponseEntity<?> vote(@PathVariable Long pollId, @PathVariable Long optionId) {

		try {
			Poll updatedPoll = pollService.vote(pollId, optionId);

			return ResponseEntity.ok(updatedPoll);

		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}

	}
}
