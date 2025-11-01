package com.facebook.payments.shipping.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;

/* loaded from: classes9.dex */
public final class PaymentsFormSelectFieldItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(41);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PaymentsFormSelectFieldItem) {
                PaymentsFormSelectFieldItem paymentsFormSelectFieldItem = (PaymentsFormSelectFieldItem) obj;
                if (!C24750yX.areEqual(this.A00, paymentsFormSelectFieldItem.A00) || !C24750yX.areEqual(this.A01, paymentsFormSelectFieldItem.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        String str = this.A01;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
