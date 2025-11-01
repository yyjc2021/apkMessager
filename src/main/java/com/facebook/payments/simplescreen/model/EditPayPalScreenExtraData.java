package com.facebook.payments.simplescreen.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;

/* loaded from: classes9.dex */
public final class EditPayPalScreenExtraData implements Parcelable, SimpleScreenExtraData {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(48);
    public PayPalBillingAgreement A00;
    public Set A01;
    public boolean A02;

    public PayPalBillingAgreement A00() {
        if (this.A01.contains("paypal_billing_agreement")) {
            return this.A00;
        }
        synchronized (this) {
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EditPayPalScreenExtraData) {
                EditPayPalScreenExtraData editPayPalScreenExtraData = (EditPayPalScreenExtraData) obj;
                if (this.A02 != editPayPalScreenExtraData.A02 || !C24750yX.areEqual(A00(), editPayPalScreenExtraData.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A05(this.A02));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A02 ? 1 : 0);
        PayPalBillingAgreement payPalBillingAgreement = this.A00;
        if (payPalBillingAgreement == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            payPalBillingAgreement.writeToParcel(parcel, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A01);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
