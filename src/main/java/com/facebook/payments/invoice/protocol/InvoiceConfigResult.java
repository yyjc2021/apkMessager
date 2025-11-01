package com.facebook.payments.invoice.protocol;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.cart.model.SimpleCartScreenConfig;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class InvoiceConfigResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(20);
    public Uri A00;
    public SimpleCartScreenConfig A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
    }
}
