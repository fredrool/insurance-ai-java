package com.insuranceai.insurance_ai_java.claim;

import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class ClaimService {

	private final Map<String, ClaimRecord> claims = Map.of(
			"CLM-001", new ClaimRecord("CLM-001", "under_review", "water_damage"),
			"CLM-002", new ClaimRecord("CLM-002", "approved", "vehicle_collision"),
			"CLM-003", new ClaimRecord("CLM-003", "rejected", "theft"));

	public ClaimLookupResult findById(String claimId) {
		ClaimRecord claim = claims.get(claimId);
		if (claim == null) {
			return ClaimLookupResult.notFound(claimId);
		}
		return ClaimLookupResult.found(claim.id(), claim.status(), claim.type());
	}

	private record ClaimRecord(String id, String status, String type) {
	}

}