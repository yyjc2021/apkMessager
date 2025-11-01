package com.fbpay.w3c;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC44814L6t;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class Email implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(39);
    public Boolean A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Email) {
                Email email = (Email) obj;
                if (!C24750yX.areEqual(this.A01, email.A01) || !C24750yX.areEqual(this.A02, email.A02) || !C24750yX.areEqual(this.A00, email.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A02, C2N6.A03(this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        Boolean bool = this.A00;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            AbstractC44814L6t.A15(parcel, bool);
        }
    }
}
