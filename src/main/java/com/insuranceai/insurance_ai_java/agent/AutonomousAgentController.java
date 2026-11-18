package com.insuranceai.insurance_ai_java.agent;

import org.springframework.http.HttpStatus;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/agents/autonomous")
public class AutonomousAgentController {

	private final AutonomousAgentService autonomousAgentService;

	public AutonomousAgentController(AutonomousAgentService autonomousAgentService) {
		this.autonomousAgentService = autonomousAgentService;
	}

	@PostMapping("/ask")
	public AutonomousAskResponse ask(@RequestBody AutonomousAskRequest request) {
		if (!StringUtils.hasText(request.message())) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "message must not be blank");
		}
		return new AutonomousAskResponse(autonomousAgentService.ask(request.message()));
	}

}