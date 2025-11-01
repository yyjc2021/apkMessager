package com.facebook.payments.contactinfo.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class EmailInfoCheckoutParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(98);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EmailInfoCheckoutParams) {
                EmailInfoCheckoutParams emailInfoCheckoutParams = (EmailInfoCheckoutParams) obj;
                if (!C24750yX.areEqual(this.A00, emailInfoCheckoutParams.A00) || !C24750yX.areEqual(this.A01, emailInfoCheckoutParams.A01) || !C24750yX.areEqual(this.A02, emailInfoCheckoutParams.A02) || !C24750yX.areEqual(this.A03, emailInfoCheckoutParams.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        String str = this.A03;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
