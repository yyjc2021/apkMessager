package com.facebook.payments.invoice.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class InvoiceCartScreenConfigFetchParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(18);
    public long A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
    }
}
