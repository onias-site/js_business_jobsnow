package com.js.status.data.exclusion;

import com.ccp.process.CcpProcessStatus;

/** Statuses of the confirmation of the exclusion of data refused before the exclusion. */
public enum JsProcessStatusConfirmDataExclusion implements CcpProcessStatus{
	/** Status 404: no pending request with this e-mail and token (a wrong token, or one that expired). */
	requestNotFound(404),
	/** Status 409: the request with this e-mail and token was already confirmed. */
	alreadyConfirmed(409),
	;

	/** The HTTP status code. */
	public final int status;

	/**
	 * Associates the HTTP status code.
	 * @param status the HTTP status code
	 */
	private JsProcessStatusConfirmDataExclusion(int status) {
		this.status = status;
	}

	/**
	 * Returns the HTTP status code.
	 * @return the status code
	 */
	public int asNumber() {
		return this.status;
	}
}
