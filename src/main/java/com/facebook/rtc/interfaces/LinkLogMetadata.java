package com.facebook.rtc.interfaces;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44839L7x;
import p000X.ECI;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class LinkLogMetadata implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(45);
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public LinkLogMetadata(Parcel parcel) {
        if (ECI.A03(parcel, this) == 0) {
            this.A01 = null;
        } else {
            this.A01 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A02 = null;
        } else {
            this.A02 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A03 = null;
        } else {
            this.A03 = parcel.readString();
        }
        this.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
        this.A05 = C18P.A0j(parcel);
        this.A00 = parcel.readLong();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LinkLogMetadata) {
                LinkLogMetadata linkLogMetadata = (LinkLogMetadata) obj;
                if (!C24750yX.areEqual(this.A01, linkLogMetadata.A01) || !C24750yX.areEqual(this.A02, linkLogMetadata.A02) || !C24750yX.areEqual(this.A03, linkLogMetadata.A03) || !C24750yX.areEqual(this.A04, linkLogMetadata.A04) || !C24750yX.areEqual(this.A05, linkLogMetadata.A05) || this.A00 != linkLogMetadata.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))))), this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeLong(this.A00);
    }
}
