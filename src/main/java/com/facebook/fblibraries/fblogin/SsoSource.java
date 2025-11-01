package com.facebook.fblibraries.fblogin;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C186178pZ;

/* loaded from: classes4.dex */
public final class SsoSource implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(5);
    public final int A00;
    public final int A01;
    public final String A02;
    public final String A03;

    public SsoSource(Parcel parcel) {
        this.A01 = parcel.readInt();
        this.A03 = parcel.readString();
        this.A00 = parcel.readInt();
        this.A02 = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SsoSource{sourceType=");
        sbA0k.append(this.A01 == 0 ? "ContentProvider" : "AccountManager");
        sbA0k.append(", sourceString='");
        sbA0k.append(this.A03);
        sbA0k.append('\'');
        String str = this.A02;
        sbA0k.append(str != null ? AbstractC10760Rg.A0k(", providerNameOverride='", str, "'") : "");
        return AnonymousClass001.A0f(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A02);
    }

    public SsoSource(int i) {
        this.A01 = 0;
        this.A03 = "com.facebook.katana";
        this.A00 = i;
        this.A02 = null;
    }

    public SsoSource(int i, String str) {
        this.A01 = i;
        this.A03 = str;
        this.A00 = 0;
        this.A02 = null;
    }
}
