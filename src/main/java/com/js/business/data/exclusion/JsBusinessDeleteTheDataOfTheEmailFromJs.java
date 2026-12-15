package com.js.business.data.exclusion;

import com.jn.business.data.exclusion.JnBusinessDeleteTheDataOfTheEmail;
import com.js.entities.JsEntityLoginAnswers;
import com.js.entities.JsEntityLoginPassword;
import com.js.entities.JsEntityLoginPasswordAttempts;
import com.js.entities.JsEntityLoginSessionConflict;
import com.js.entities.JsEntityLoginSessionTokenAttempts;
import com.js.entities.JsEntityLoginToken;
import com.js.entities.JsEntityLoginTokenAttempts;
import com.js.entities.JsEntityLoginTokenRequestResend;
import com.js.entities.JsEntityLoginTokenRequestUnlock;
import com.js.entities.JsEntityLoginTokenResentWithoutPassword;

/**
 * Subscriber of the delete of {@code jn_data_exclusion_request_pending} (through {@code jn_write_event_subscribers}), that
 * is, of the exclusion of the data of an e-mail confirmed by its owner: deletes the e-mail from every entity of js whose
 * only primary key field is {@code email}, main and twin sides. Runs in the consumer of the messaging.
 */
public class JsBusinessDeleteTheDataOfTheEmailFromJs extends JnBusinessDeleteTheDataOfTheEmail {

	/** Names the entities of js. */
	public JsBusinessDeleteTheDataOfTheEmailFromJs() {
		super(
				JsEntityLoginAnswers.ENTITY,
				JsEntityLoginPassword.ENTITY,
				JsEntityLoginPasswordAttempts.ENTITY,
				JsEntityLoginSessionConflict.ENTITY,
				JsEntityLoginSessionTokenAttempts.ENTITY,
				JsEntityLoginToken.ENTITY,
				JsEntityLoginTokenAttempts.ENTITY,
				JsEntityLoginTokenRequestResend.ENTITY,
				JsEntityLoginTokenRequestUnlock.ENTITY,
				JsEntityLoginTokenResentWithoutPassword.ENTITY
				);
	}
}
