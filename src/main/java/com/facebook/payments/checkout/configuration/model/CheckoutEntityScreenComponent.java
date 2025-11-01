package com.facebook.payments.checkout.configuration.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC44815L6u;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.L8J;
import p000X.Lf3;

/* loaded from: classes9.dex */
public final class CheckoutEntityScreenComponent implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(66);
    public Lf3 A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CheckoutEntityScreenComponent) {
                CheckoutEntityScreenComponent checkoutEntityScreenComponent = (CheckoutEntityScreenComponent) obj;
                if (!C24750yX.areEqual(this.A01, checkoutEntityScreenComponent.A01) || !C24750yX.areEqual(this.A00, checkoutEntityScreenComponent.A00) || !C24750yX.areEqual(this.A02, checkoutEntityScreenComponent.A02) || !C24750yX.areEqual(this.A03, checkoutEntityScreenComponent.A03) || !C24750yX.areEqual(this.A04, checkoutEntityScreenComponent.A04) || !C24750yX.areEqual(this.A05, checkoutEntityScreenComponent.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A03(this.A01))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        AbstractC44815L6u.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A02);
        parcel.writeString(this.A03);
        C18P.A10(parcel, this.A04);
        parcel.writeString(this.A05);
    }
}
