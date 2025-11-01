package com.facebook.payments.p2p.service.model.verification;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.payments.p2p.model.verification.ScreenData;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C48759NRt;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = VerifyPaymentResultDeserializer.class)
/* loaded from: classes9.dex */
public class VerifyPaymentResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(99);

    @JsonProperty("fallback_msite")
    public boolean mFallbackMSite = false;

    @JsonProperty("fallback_uri")
    public String mFallbackUri = null;

    @JsonProperty("screen")
    public String mScreen = null;

    @JsonProperty("screen_data")
    public ScreenData mScreenData = null;

    public VerifyPaymentResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mFallbackMSite ? 1 : 0);
        parcel.writeString(this.mFallbackUri);
        parcel.writeString(this.mScreen);
        parcel.writeParcelable(this.mScreenData, 0);
    }
}
