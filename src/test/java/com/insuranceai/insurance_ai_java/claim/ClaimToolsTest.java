package com.insuranceai.insurance_ai_java.claim;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ClaimToolsTest {

	@Mock
	private ClaimService claimService;

	@InjectMocks
	private ClaimTools claimTools;

	@Test
	void getClaimStatusDelegatesToClaimServiceForKnownClaim() {
		given(claimService.findById("CLM-001"))
				.willReturn(ClaimLookupResult.found("CLM-001", "under_review", "water_damage"));

		String toolResult = claimTools.getClaimStatus("CLM-001");

		assertThat(toolResult).isEqualTo("claimId=CLM-001, status=under_review, type=water_damage");
		verify(claimService).findById("CLM-001");
	}

	@Test
	void getClaimStatusReportsNotFoundForUnknownClaim() {
		given(claimService.findById("CLM-404"))
				.willReturn(ClaimLookupResult.notFound("CLM-404"));

		String toolResult = claimTools.getClaimStatus("CLM-404");

		assertThat(toolResult).isEqualTo("NOT_FOUND: no claim exists with id CLM-404");
		verify(claimService).findById("CLM-404");
	}

}