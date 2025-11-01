package com.fbpay.hub.paymentmethods.api;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class FbPayBankAccount implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(28);
    public String A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof FbPayBankAccount) && C24750yX.areEqual(this.A00, ((FbPayBankAccount) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
    }
}
