package com.facebook.payments.receipt.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import p000X.C44888LAh;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ReceiptCommonParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(33);
    public PaymentsDecoratorParams A00;
    public ReceiptComponentControllerParams A01;
    public String A02;

    public ReceiptCommonParams(PaymentsDecoratorParams paymentsDecoratorParams, ReceiptComponentControllerParams receiptComponentControllerParams, String str) {
        this.A01 = receiptComponentControllerParams;
        this.A00 = paymentsDecoratorParams;
        this.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
    }
}
