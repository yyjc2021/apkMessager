package com.facebook.payments.p2m.attachreceipt.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;

/* loaded from: classes8.dex */
public final class BankAccountDetail implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C48759NRt(22);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BankAccountDetail) {
                BankAccountDetail bankAccountDetail = (BankAccountDetail) obj;
                if (!C24750yX.areEqual(this.A00, bankAccountDetail.A00) || !C24750yX.areEqual(this.A01, bankAccountDetail.A01) || !C24750yX.areEqual(this.A02, bankAccountDetail.A02) || !C24750yX.areEqual(this.A03, bankAccountDetail.A03) || !C24750yX.areEqual(this.A04, bankAccountDetail.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        parcel.writeString(this.A01);
        C18P.A10(parcel, this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
    }
}
