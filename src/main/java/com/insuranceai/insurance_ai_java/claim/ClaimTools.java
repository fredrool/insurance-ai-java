package com.insuranceai.insurance_ai_java.claim;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class ClaimTools {

	private static final Logger log = LoggerFactory.getLogger(ClaimTools.class);

	private final ClaimService claimService;

	public ClaimTools(ClaimService claimService) {
		this.claimService = claimService;
	}

	@Tool(description = """
			Look up the current status and claim type for an insurance claim by its ID \
			(for example CLM-001). Use this whenever the user asks about a specific claim's status. \
			Returns a not-found indicator when the claim ID is unknown.""")
	public String getClaimStatus(
			@ToolParam(description = "Insurance claim identifier, such as CLM-001") String claimId) {
		log.info("Tool getClaimStatus invoked for claimId={}", claimId);
		ClaimLookupResult result = claimService.findById(claimId);
		if (!result.found()) {
			return "NOT_FOUND: no claim exists with id " + result.claimId();
		}
		return "claimId=" + result.claimId() + ", status=" + result.status() + ", type=" + result.type();
	}

}