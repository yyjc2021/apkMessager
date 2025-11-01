package com.facebook.payments.confirmation;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class ConfirmationCommonParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(87);
    public Intent A00;
    public Parcelable A01;
    public ConfirmationCommonParamsCore A02;
    public String A03;
    public String A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
    }
}
