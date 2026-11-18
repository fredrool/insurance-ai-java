package com.insuranceai.insurance_ai_java.claim;

public record ClaimLookupResult(boolean found, String claimId, String status, String type) {

	public static ClaimLookupResult notFound(String claimId) {
		return new ClaimLookupResult(false, claimId, null, null);
	}

	public static ClaimLookupResult found(String claimId, String status, String type) {
		return new ClaimLookupResult(true, claimId, status, type);
	}

}