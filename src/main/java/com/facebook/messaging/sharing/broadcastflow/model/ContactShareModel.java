package com.facebook.messaging.sharing.broadcastflow.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class ContactShareModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(64);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;
    public boolean A08;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ContactShareModel) {
                ContactShareModel contactShareModel = (ContactShareModel) obj;
                if (!C24750yX.areEqual(this.A00, contactShareModel.A00) || !C24750yX.areEqual(this.A01, contactShareModel.A01) || !C24750yX.areEqual(this.A02, contactShareModel.A02) || this.A07 != contactShareModel.A07 || this.A08 != contactShareModel.A08 || !C24750yX.areEqual(this.A03, contactShareModel.A03) || !C24750yX.areEqual(this.A04, contactShareModel.A04) || !C24750yX.areEqual(this.A05, contactShareModel.A05) || !C24750yX.areEqual(this.A06, contactShareModel.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))), this.A07), this.A08)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeString(this.A06);
    }
}
