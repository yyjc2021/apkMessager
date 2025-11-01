package com.facebook.crossposting.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165647oU;
import p000X.AbstractC44810L6p;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECJ;
import p000X.EnumC52223Pgm;
import p000X.PgE;

/* loaded from: classes10.dex */
public final class ShareToInstagramDestinationModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(68);
    public EnumC52223Pgm A00;
    public PgE A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ShareToInstagramDestinationModel) {
                ShareToInstagramDestinationModel shareToInstagramDestinationModel = (ShareToInstagramDestinationModel) obj;
                if (this.A00 != shareToInstagramDestinationModel.A00 || this.A05 != shareToInstagramDestinationModel.A05 || !C24750yX.areEqual(this.A02, shareToInstagramDestinationModel.A02) || this.A01 != shareToInstagramDestinationModel.A01 || !C24750yX.areEqual(this.A03, shareToInstagramDestinationModel.A03) || !C24750yX.areEqual(this.A04, shareToInstagramDestinationModel.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, (C2N6.A04(this.A02, C2N6.A02(AbstractC165647oU.A08(this.A00) + 31, this.A05)) * 31) + ECJ.A01(this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A00);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeString(this.A02);
        C18P.A0x(parcel, this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
    }
}
