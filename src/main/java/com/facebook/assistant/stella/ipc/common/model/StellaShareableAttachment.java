package com.facebook.assistant.stella.ipc.common.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.annotation.JsonProperty;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes7.dex */
public class StellaShareableAttachment {

    @JsonProperty("type")
    public String type;

    @JsonProperty(TraceFieldType.Uri)
    public String uri;
}
