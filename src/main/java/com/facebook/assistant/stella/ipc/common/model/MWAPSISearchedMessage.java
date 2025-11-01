package com.facebook.assistant.stella.ipc.common.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes7.dex */
public class MWAPSISearchedMessage {

    @JsonProperty("confidenceScore")
    public Double confidenceScore;

    @JsonProperty("isContextMessage")
    public boolean isContextMessage;

    @JsonProperty("isUnreadMessage")
    public boolean isUnreadMessage;

    @JsonProperty("messageContent")
    public String messageContent;

    @JsonProperty("senderName")
    public String senderName;

    @JsonProperty("timestampMs")
    public long timestampMs;
}
