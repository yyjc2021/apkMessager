package com.facebook.payments.cart.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.invoice.protocol.InvoiceCartScreenConfigFetchParams;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import p000X.C51T;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class PaymentsCartParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(58);
    public PaymentsDecoratorParams A00;
    public InvoiceCartScreenConfigFetchParams A01;
    public PaymentsLoggingSessionData A02;
    public PaymentItemType A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C51T.A0F(parcel, this.A03);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A06);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
    }
}
