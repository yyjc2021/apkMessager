package com.facebook.assistant.stella.ipc.common.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@AutoGenJsonSerializer
@JsonDeserialize(using = StellaInboxMessageDeserializer.class)
@JsonSerialize(using = StellaInboxMessageSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes5.dex */
public class MWAPSISearchedConversation {

    @JsonProperty("messages")
    public MWAPSISearchedMessage[] messages;
}
