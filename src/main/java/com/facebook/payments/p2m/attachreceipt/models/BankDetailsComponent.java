package com.facebook.payments.p2m.attachreceipt.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;
import p000X.C4GG;

/* loaded from: classes8.dex */
public final class BankDetailsComponent implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C48759NRt(23);
    public ImmutableList A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BankDetailsComponent) {
                BankDetailsComponent bankDetailsComponent = (BankDetailsComponent) obj;
                if (!C24750yX.areEqual(this.A00, bankDetailsComponent.A00) || !C24750yX.areEqual(this.A01, bankDetailsComponent.A01) || !C24750yX.areEqual(this.A02, bankDetailsComponent.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((BankAccountDetail) c4ggA0a.next(), i);
        }
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
