package com.facebook.payments.p2p.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.MoreObjects;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.C48759NRt;
import p000X.InterfaceC39491no;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = P2pCreditCardDeserializer.class)
/* loaded from: classes9.dex */
public class P2pCreditCard implements Parcelable, InterfaceC39491no {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(46);

    @JsonProperty("credential_id")
    public String mCredentialId = null;

    @JsonProperty("number")
    public String mLastFourDigits = null;

    @JsonProperty("expire_month")
    public int mExpirationMonth = -1;

    @JsonProperty("expire_year")
    public int mExpirationYear = -1;

    @JsonProperty("address")
    public Address mAddress = null;

    @JsonProperty("association")
    public String mAssociation = null;

    public P2pCreditCard() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC39491no
    public /* bridge */ /* synthetic */ void Ci1() {
        AbstractC44812L6r.A1V(this.mLastFourDigits);
        AbstractC44812L6r.A1V(this.mAssociation);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("credential_id", this.mCredentialId);
        stringHelper.add("number", this.mLastFourDigits);
        stringHelper.add("expire_month", this.mExpirationMonth);
        stringHelper.add("expire_year", this.mExpirationYear);
        stringHelper.add("address", this.mAddress.toString());
        return AbstractC44813L6s.A0e(stringHelper, this.mAssociation, "association");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mCredentialId);
        parcel.writeString(this.mLastFourDigits);
        parcel.writeInt(this.mExpirationMonth);
        parcel.writeInt(this.mExpirationYear);
        parcel.writeParcelable(this.mAddress, i);
        parcel.writeString(this.mAssociation);
    }
}
