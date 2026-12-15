package com.js.services;

import com.ccp.decorators.CcpJsonFieldName;
import com.ccp.json.validations.fields.annotations.CcpJsonCopyFieldValidationsFrom;
import com.ccp.json.validations.fields.annotations.CcpJsonFieldValidatorRequired;
import com.jn.entities.JnEntityDataExclusionRequestPending;

/** Input validation of {@link JsServiceDataExclusion#RequestDataExclusion}. */
enum RequestDataExclusion implements CcpJsonFieldName{
	/** The {@code email} field: validated as in {@code JnEntityDataExclusionRequestPending}, required. */
	@CcpJsonCopyFieldValidationsFrom(JnEntityDataExclusionRequestPending.Fields.class)
	@CcpJsonFieldValidatorRequired
	email,

	/** The {@code language} field: the language of the e-mail, validated as in {@code JnEntityDataExclusionRequestPending}, required. */
	@CcpJsonCopyFieldValidationsFrom(JnEntityDataExclusionRequestPending.Fields.class)
	@CcpJsonFieldValidatorRequired
	language,
}
