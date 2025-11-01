package com.facebook.messaging.business.common.calltoaction.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.HVy;

/* loaded from: classes8.dex */
public final class CTAPaymentInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(77);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
    }
}
