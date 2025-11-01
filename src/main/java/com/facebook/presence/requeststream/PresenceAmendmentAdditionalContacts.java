package com.facebook.presence.requeststream;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import p000X.FTZ;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes7.dex */
public abstract class PresenceAmendmentAdditionalContacts extends FTZ {

    @JsonProperty("additionalContacts")
    public final List<String> additionalContacts;

    @JsonProperty("requestId")
    public final String requestId;
}
