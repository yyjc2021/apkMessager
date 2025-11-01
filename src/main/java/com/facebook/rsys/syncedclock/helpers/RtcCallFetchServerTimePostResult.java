package com.facebook.rsys.syncedclock.helpers;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C18O;

@AutoGenJsonDeserializer
@JsonDeserialize(using = RtcCallFetchServerTimePostResultDeserializer.class)
/* loaded from: classes5.dex */
public class RtcCallFetchServerTimePostResult {

    @JsonProperty("client_time_ms")
    public final Long clientTimeMs;

    @JsonProperty("request_time_ms")
    public final Long requestTimeMs;

    @JsonProperty("server_time_ms")
    public final Long serverTimeMs;

    public RtcCallFetchServerTimePostResult() {
        Long lA0Z = C18O.A0Z();
        this.serverTimeMs = lA0Z;
        this.clientTimeMs = lA0Z;
        this.requestTimeMs = lA0Z;
    }
}
