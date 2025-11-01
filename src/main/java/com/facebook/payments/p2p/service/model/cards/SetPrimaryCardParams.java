package com.facebook.payments.p2p.service.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import p000X.AbstractC44813L6s;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class SetPrimaryCardParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(68);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("credentialId", this.A00);
        return AbstractC44813L6s.A0e(stringHelper, this.A01, "userId");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
