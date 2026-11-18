package com.insuranceai.insurance_ai_java.claim;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ClaimServiceTest {

	private ClaimService claimService;

	@BeforeEach
	void setUp() {
		claimService = new ClaimService();
	}

	@Test
	void findByIdReturnsKnownClaims() {
		assertThat(claimService.findById("CLM-001"))
				.isEqualTo(ClaimLookupResult.found("CLM-001", "under_review", "water_damage"));
		assertThat(claimService.findById("CLM-002"))
				.isEqualTo(ClaimLookupResult.found("CLM-002", "approved", "vehicle_collision"));
		assertThat(claimService.findById("CLM-003"))
				.isEqualTo(ClaimLookupResult.found("CLM-003", "rejected", "theft"));
	}

	@Test
	void findByIdReturnsNotFoundForUnknownClaim() {
		assertThat(claimService.findById("CLM-999"))
				.isEqualTo(ClaimLookupResult.notFound("CLM-999"));
	}

}