package com.facebook.push.fbpushtokencommon;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC29281Ij;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93764aE;
import p000X.C24750yX;
import p000X.C44839L7x;

/* loaded from: classes9.dex */
public final class ZRParams implements Parcelable {
    public static final C44839L7x CREATOR = C44839L7x.A0H(24);
    public final String A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    public ZRParams(boolean z, String str, String str2, String str3) {
        AbstractC93764aE.A0k(2, str, str2, str3);
        this.A03 = z;
        this.A01 = str;
        this.A02 = str2;
        this.A00 = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ZRParams) {
                ZRParams zRParams = (ZRParams) obj;
                if (this.A03 != zRParams.A03 || !AbstractC29281Ij.A0B(this.A01, zRParams.A01) || !AbstractC29281Ij.A0B(this.A02, zRParams.A02) || !AbstractC29281Ij.A0B(this.A00, zRParams.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC44814L6t.A03(Boolean.valueOf(this.A03), this.A01, this.A02, this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
    }

    public ZRParams() {
        this(false, "", "", "");
    }
}
