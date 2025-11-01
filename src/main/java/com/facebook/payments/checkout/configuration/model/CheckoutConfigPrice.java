package com.facebook.payments.checkout.configuration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.currency.CurrencyAmount;
import com.google.common.collect.ImmutableList;
import p000X.AnonymousClass001;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class CheckoutConfigPrice implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(61);
    public CheckoutItem A00;
    public CurrencyAmount A01;
    public ImmutableList A02;
    public String A03;
    public String A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k;
        Object obj = this.A01;
        if (!AnonymousClass001.A1S(obj)) {
            obj = this.A02;
            boolean zA1S = AnonymousClass001.A1S(obj);
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append(this.A03);
            if (!zA1S) {
                sbA0k.append(":");
                sbA0k.append(this.A04);
            }
            return sbA0k.toString();
        }
        sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A03);
        sbA0k.append(":");
        sbA0k.append(obj);
        return sbA0k.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeList(this.A02);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A04);
        parcel.writeParcelable(this.A00, i);
    }
}
