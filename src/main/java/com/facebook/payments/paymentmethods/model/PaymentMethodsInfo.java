package com.facebook.payments.paymentmethods.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.locale.Country;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC93734aB;
import p000X.C44888LAh;
import p000X.C4GG;
import p000X.ML4;

/* loaded from: classes9.dex */
public final class PaymentMethodsInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(21);
    public Country A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public String A04;
    public String A05;

    public PaymentMethod A00(String str) {
        C4GG it = this.A03.iterator();
        while (it.hasNext()) {
            PaymentMethod paymentMethod = (PaymentMethod) it.next();
            if (paymentMethod.getId().equals(str)) {
                return paymentMethod;
            }
        }
        return null;
    }

    public ImmutableList A01() {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG it = this.A03.iterator();
        while (it.hasNext()) {
            PaymentMethod paymentMethod = (PaymentMethod) it.next();
            if (ML4.A03.equals(paymentMethod.BLQ()) && (paymentMethod instanceof CreditCard) && !((CreditCard) paymentMethod).A04) {
                builderA0x.add((Object) paymentMethod);
            }
        }
        return builderA0x.build();
    }

    public ImmutableList A02() {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG it = this.A03.iterator();
        while (it.hasNext()) {
            PaymentMethod paymentMethod = (PaymentMethod) it.next();
            if (!ML4.A03.equals(paymentMethod.BLQ()) || !(paymentMethod instanceof CreditCard) || ((CreditCard) paymentMethod).A04) {
                builderA0x.add((Object) paymentMethod);
            }
        }
        return builderA0x.build();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeList(this.A03);
        parcel.writeList(this.A02);
        parcel.writeList(this.A01);
    }
}
