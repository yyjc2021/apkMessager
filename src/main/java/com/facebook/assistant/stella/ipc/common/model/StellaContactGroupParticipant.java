package com.facebook.assistant.stella.ipc.common.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes7.dex */
public class StellaContactGroupParticipant {

    /* renamed from: id */
    @JsonProperty("id")
    public String f3499id;

    @JsonProperty("name")
    public String name;
}
