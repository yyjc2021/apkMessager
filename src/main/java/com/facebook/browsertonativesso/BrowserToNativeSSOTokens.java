package com.facebook.browsertonativesso;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.L85;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = BrowserToNativeSSOTokensDeserializer.class)
/* loaded from: classes9.dex */
public class BrowserToNativeSSOTokens implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(67);

    @JsonProperty("t1")
    public String plainTextToken = null;

    @JsonProperty("t2")
    public String encryptedToken = null;

    public BrowserToNativeSSOTokens() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.plainTextToken);
        parcel.writeString(this.encryptedToken);
    }
}
