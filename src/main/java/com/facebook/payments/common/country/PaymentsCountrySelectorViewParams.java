package com.facebook.payments.common.country;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.locale.Country;
import com.facebook.payments.model.PaymentItemType;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class PaymentsCountrySelectorViewParams implements Parcelable {
    public static volatile Country A03;
    public static final Parcelable.Creator CREATOR = L8J.A00(86);
    public Country A00;
    public PaymentItemType A01;
    public Set A02;

    public Country A00() {
        if (this.A02.contains("selectedCountry")) {
            return this.A00;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = Country.A01;
                }
            }
        }
        return A03;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PaymentsCountrySelectorViewParams) {
                PaymentsCountrySelectorViewParams paymentsCountrySelectorViewParams = (PaymentsCountrySelectorViewParams) obj;
                if (this.A01 != paymentsCountrySelectorViewParams.A01 || !C24750yX.areEqual(A00(), paymentsCountrySelectorViewParams.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), AbstractC165647oU.A08(this.A01) + 31);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC93734aB.A1J(parcel, this.A01);
        AbstractC44815L6u.A0w(parcel, this.A00, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A02);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
