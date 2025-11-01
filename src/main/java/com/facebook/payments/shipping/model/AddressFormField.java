package com.facebook.payments.shipping.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.C4GG;
import p000X.ECK;

/* loaded from: classes9.dex */
public final class AddressFormField implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(39);
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AddressFormField) {
                AddressFormField addressFormField = (AddressFormField) obj;
                if (!C24750yX.areEqual(this.A02, addressFormField.A02) || !C24750yX.areEqual(this.A03, addressFormField.A03) || !C24750yX.areEqual(this.A04, addressFormField.A04) || this.A09 != addressFormField.A09 || !C24750yX.areEqual(this.A05, addressFormField.A05) || !C24750yX.areEqual(this.A06, addressFormField.A06) || !C24750yX.areEqual(this.A00, addressFormField.A00) || !C24750yX.areEqual(this.A01, addressFormField.A01) || !C24750yX.areEqual(this.A07, addressFormField.A07) || !C24750yX.areEqual(this.A08, addressFormField.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A02(C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A03(this.A02))), this.A09)))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        parcel.writeInt(this.A09 ? 1 : 0);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((PaymentsFormSelectFieldItem) c4ggA16.next(), i);
            }
        }
        ImmutableList immutableList2 = this.A01;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                parcel.writeParcelable((PaymentsFormValidationRule) c4ggA162.next(), i);
            }
        }
        C18P.A10(parcel, this.A07);
        String str = this.A08;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
