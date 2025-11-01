package com.facebook.assistant.stella.ipc.common.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes7.dex */
public class StellaPaginatedContactsResult {

    @JsonProperty("contacts")
    public StellaContacts contacts;

    @JsonProperty("pageNumber")
    public int pageNumber;

    @JsonProperty("totalPages")
    public int totalPages;
}
