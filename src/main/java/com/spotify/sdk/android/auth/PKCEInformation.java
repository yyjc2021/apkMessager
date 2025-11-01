package com.spotify.sdk.android.auth;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC36437HSs;
import p000X.AbstractC57752iI;
import p000X.C42123Jvq;

/* loaded from: classes9.dex */
public final class PKCEInformation implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C42123Jvq(85);
    public String A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                PKCEInformation pKCEInformation = (PKCEInformation) obj;
                if (!AbstractC57752iI.A00(this.A02, pKCEInformation.A02) || !AbstractC57752iI.A00(this.A00, pKCEInformation.A00) || !AbstractC57752iI.A00(this.A01, pKCEInformation.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(this.A02, this.A00, this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
