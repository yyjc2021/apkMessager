package com.facebook.payments.auth.pin.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import p000X.L8J;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PaymentPinStatus implements Parcelable {
    public static final PaymentPinStatus A04;
    public static final Parcelable.Creator CREATOR;
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;
    public boolean A03;

    static {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        PaymentPinStatus paymentPinStatus = new PaymentPinStatus();
        paymentPinStatus.A02 = null;
        paymentPinStatus.A03 = false;
        Preconditions.checkNotNull(immutableListM410of);
        paymentPinStatus.A00 = immutableListM410of;
        Preconditions.checkNotNull(immutableListM410of2);
        paymentPinStatus.A01 = immutableListM410of2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = paymentPinStatus;
        CREATOR = L8J.A00(50);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeStringList(this.A00);
        parcel.writeStringList(this.A01);
    }
}
