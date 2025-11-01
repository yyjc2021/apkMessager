package com.facebook.payments.form.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Currency;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class ShippingMethodFormData implements PaymentsFormData {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(14);
    public Currency A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.A00);
    }
}
