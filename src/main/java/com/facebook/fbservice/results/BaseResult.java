package com.facebook.fbservice.results;

import android.os.Parcel;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import p000X.EnumC94414bQ;

@AutoGenJsonDeserializer
/* loaded from: classes7.dex */
public class BaseResult {

    @JsonProperty("clientTimeMs")
    public final long clientTimeMs;

    @JsonProperty("freshness")
    public final EnumC94414bQ freshness;

    public BaseResult(Parcel parcel) {
        this.freshness = (EnumC94414bQ) parcel.readSerializable();
        this.clientTimeMs = parcel.readLong();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.freshness);
        parcel.writeLong(this.clientTimeMs);
    }

    public BaseResult(EnumC94414bQ enumC94414bQ, long j) {
        this.freshness = enumC94414bQ;
        this.clientTimeMs = j;
    }

    public BaseResult() {
        this(null, 0L);
    }
}
