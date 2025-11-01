package com.fbpay.w3c;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48761NRv;
import p000X.C4GG;
import p000X.ECK;

/* loaded from: classes9.dex */
public final class Contact implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(38);
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Contact) {
                Contact contact = (Contact) obj;
                if (!C24750yX.areEqual(this.A00, contact.A00) || !C24750yX.areEqual(this.A02, contact.A02) || !C24750yX.areEqual(this.A01, contact.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A02, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((Email) c4ggA0a.next(), i);
        }
        ECK.A1N(parcel, this.A02);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A01);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((Phone) c4ggA0a2.next(), i);
        }
    }
}
