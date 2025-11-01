package com.facebook.messaging.quickpromotion.chatentity.models;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
@JsonSerialize(using = FeedbackOnQPMessageActionParamSerializer.class)
/* loaded from: classes5.dex */
public final class FeedbackOnQPMessageActionParam {
    public FbUserSession A00;

    @JsonProperty("positive_feedback")
    public boolean positiveFeedback;

    @JsonProperty("qp_id")
    public String qpId;
}
