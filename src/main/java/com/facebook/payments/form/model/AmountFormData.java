package com.facebook.payments.form.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.currency.CurrencyAmount;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class AmountFormData implements Parcelable, PaymentsFormData {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(6);
    public CurrencyAmount A00;
    public CurrencyAmount A01;
    public FormFieldAttributes A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AmountFormData) {
                AmountFormData amountFormData = (AmountFormData) obj;
                if (!C24750yX.areEqual(this.A03, amountFormData.A03) || !C24750yX.areEqual(this.A02, amountFormData.A02) || !C24750yX.areEqual(this.A04, amountFormData.A04) || this.A07 != amountFormData.A07 || !C24750yX.areEqual(this.A00, amountFormData.A00) || !C24750yX.areEqual(this.A01, amountFormData.A01) || !C24750yX.areEqual(this.A05, amountFormData.A05) || this.A08 != amountFormData.A08 || this.A09 != amountFormData.A09 || !C24750yX.areEqual(this.A06, amountFormData.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A02(C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A02(C2N6.A04(this.A04, C2N6.A04(this.A02, C2N6.A03(this.A03))), this.A07)))), this.A08), this.A09));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        C18P.A0w(parcel, this.A02, i);
        C18P.A10(parcel, this.A04);
        parcel.writeInt(this.A07 ? 1 : 0);
        C18P.A0w(parcel, this.A00, i);
        C18P.A0w(parcel, this.A01, i);
        C18P.A10(parcel, this.A05);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        String str = this.A06;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
