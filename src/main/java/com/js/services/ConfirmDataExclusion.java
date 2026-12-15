package com.js.services;

import com.ccp.decorators.CcpJsonFieldName;
import com.ccp.json.validations.fields.annotations.CcpJsonCopyFieldValidationsFrom;
import com.ccp.json.validations.fields.annotations.CcpJsonFieldValidatorRequired;
import com.jn.entities.JnEntityDataExclusionRequestPending;

/** Input validation of {@link JsServiceDataExclusion#ConfirmDataExclusion}. */
enum ConfirmDataExclusion implements CcpJsonFieldName{
	/** The {@code email} field: validated as in {@code JnEntityDataExclusionRequestPending}, required. */
	@CcpJsonCopyFieldValidationsFrom(JnEntityDataExclusionRequestPending.Fields.class)
	@CcpJsonFieldValidatorRequired
	email,

	/** The {@code token} field: the token received by e-mail, validated as in {@code JnEntityDataExclusionRequestPending}, required. */
	@CcpJsonCopyFieldValidationsFrom(JnEntityDataExclusionRequestPending.Fields.class)
	@CcpJsonFieldValidatorRequired
	token,
}
