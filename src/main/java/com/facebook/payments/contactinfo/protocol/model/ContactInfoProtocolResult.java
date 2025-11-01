package com.facebook.payments.contactinfo.protocol.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C48759NRt;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = ContactInfoProtocolResultDeserializer.class)
/* loaded from: classes9.dex */
public class ContactInfoProtocolResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(1);

    @JsonProperty("id")
    public String mContactInfoId = null;

    public ContactInfoProtocolResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mContactInfoId);
    }
}
