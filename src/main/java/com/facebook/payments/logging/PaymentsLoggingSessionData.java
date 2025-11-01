package com.facebook.payments.logging;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC104534v3;
import p000X.C48759NRt;
import p000X.C51T;
import p000X.NDK;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = PaymentsLoggingSessionDataDeserializer.class)
/* loaded from: classes9.dex */
public class PaymentsLoggingSessionData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(21);

    @JsonProperty("external_session_id")
    public String externalSessionId;

    @JsonProperty("logging_extra_data")
    public ImmutableMap<String, String> loggingExtraData;

    @JsonProperty("payments_flow_name")
    public PaymentsFlowName paymentsFlowName;

    @JsonProperty("session_id")
    public String sessionId;

    @JsonProperty(Property.SYMBOL_Z_ORDER_SOURCE)
    public String source;

    public PaymentsLoggingSessionData(NDK ndk) {
        this.paymentsFlowName = ndk.A00;
        String str = ndk.A02;
        this.sessionId = str == null ? AbstractC104534v3.A01() : str;
        this.source = null;
        this.externalSessionId = null;
        ImmutableMap<String, String> immutableMap = ndk.A01;
        this.loggingExtraData = immutableMap == null ? RegularImmutableMap.A03 : immutableMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C51T.A0F(parcel, this.paymentsFlowName);
        parcel.writeString(this.sessionId);
        parcel.writeString(this.source);
        parcel.writeString(this.externalSessionId);
        parcel.writeMap(this.loggingExtraData);
    }

    @JsonIgnore
    public PaymentsLoggingSessionData() {
        this.paymentsFlowName = null;
        this.sessionId = null;
        this.source = null;
        this.externalSessionId = null;
        this.loggingExtraData = RegularImmutableMap.A03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
