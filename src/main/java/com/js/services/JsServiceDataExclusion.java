package com.js.services;

import com.ccp.business.CcpBusiness;
import com.ccp.constants.CcpOtherConstants;
import com.ccp.decorators.CcpJsonRepresentation;
import com.ccp.especifications.db.crud.CcpGetEntityId;
import com.ccp.especifications.db.utils.entity.CcpBusinessDeleteRecordFromEntity;
import com.ccp.especifications.db.utils.entity.CcpEntity;
import com.jn.entities.JnEntityDataExclusionRequestPending;
import com.jn.services.JnService;
import com.jn.utils.JnDeleteKeysFromCache;
import com.js.status.data.exclusion.JsProcessStatusConfirmDataExclusion;

/**
 * Service of the exclusion of the data of an e-mail, asked from the screen {@code /privacidade} of the front end (since
 * 2026-12-14). Public, as the privacy policy: who asks may not be logged in, or may have no login at all (a recruiter that
 * only receives e-mails), and the token sent to the e-mail is what proves it belongs to who asks. Each item takes its input
 * rules from the class of the same name in this package (see {@code JnService}).
 */
public enum JsServiceDataExclusion implements JnService {

	/**
	 * Saves the request ({@link JnEntityDataExclusionRequestPending}), asynchronously: its save generates the token and
	 * e-mails it, with the link of the confirmation screen. The e-mail is kept in lower case and without spaces around,
	 * as the entities keep it.
	 */
	RequestDataExclusion {
		/**
		 * Saves the request.
		 * @param json the {@code email} and the {@code language} of the e-mail
		 * @return the same JSON
		 */
		public CcpJsonRepresentation apply(CcpJsonRepresentation json) {
			CcpJsonRepresentation request = normalizeTheEmail(json);
			JnEntityDataExclusionRequestPending.ENTITY.save(request);
			return json;
		}
	},

	/**
	 * Confirms the exclusion: deletes the request, which moves it to {@code jn_data_exclusion_request_solved} and excludes the
	 * data of the e-mail, asynchronously (see {@link JnEntityDataExclusionRequestPending}). A request already confirmed gets
	 * {@code alreadyConfirmed} (409); no pending request with this e-mail and token (a wrong or expired token) gets
	 * {@code requestNotFound} (404). One read for both checks (FSED).
	 */
	ConfirmDataExclusion {
		/**
		 * Runs the checks and confirms the exclusion.
		 * @param json the {@code email} and the {@code token} received by e-mail
		 * @return the same JSON
		 */
		public CcpJsonRepresentation apply(CcpJsonRepresentation json) {
			CcpJsonRepresentation request = normalizeTheEmail(json);
			CcpEntity solvedRequests = JnEntityDataExclusionRequestPending.ENTITY.getTwinEntity();
			// deleting the pending request moves it to the twin, and its after delete excludes the data
			CcpBusiness confirmTheExclusion = new CcpBusinessDeleteRecordFromEntity(JnEntityDataExclusionRequestPending.ENTITY, request);

			new CcpGetEntityId(request)
			.toBeginProcedureAnd()
				.ifThisIdIsPresentInEntity(solvedRequests).returnStatus(JsProcessStatusConfirmDataExclusion.alreadyConfirmed).and()
				.ifThisIdIsNotPresentInEntity(JnEntityDataExclusionRequestPending.ENTITY).returnStatus(JsProcessStatusConfirmDataExclusion.requestNotFound).and()
				.executeAction(confirmTheExclusion)
				.andFinallyReturningTheseFields(JsDataExclusionResponse.inexistentField)
			.endThisProcedure(this, CcpOtherConstants.DO_NOTHING, CcpOtherConstants.DO_NOTHING, JnDeleteKeysFromCache.INSTANCE)
			;
			return json;
		}
	},
	;

	/**
	 * The e-mail in lower case and without spaces around, as the entities keep it.
	 * @param json the request
	 * @return the request with the normalized e-mail
	 */
	private static CcpJsonRepresentation normalizeTheEmail(CcpJsonRepresentation json) {
		String email = json.getAsString(JnEntityDataExclusionRequestPending.Fields.email);
		String lowerCaseEmail = email.toLowerCase();
		String normalizedEmail = lowerCaseEmail.trim();
		CcpJsonRepresentation jsonWithNormalizedEmail = json.put(JnEntityDataExclusionRequestPending.Fields.email, normalizedEmail);
		return jsonWithNormalizedEmail;
	}
}
