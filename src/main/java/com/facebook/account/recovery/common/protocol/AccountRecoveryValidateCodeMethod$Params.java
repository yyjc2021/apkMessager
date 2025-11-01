package com.facebook.account.recovery.common.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C48760NRu;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class AccountRecoveryValidateCodeMethod$Params implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(72);
    public String A08;
    public String A09;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A01 = "";
    public String A00 = "undefined";
    public String A0E = "";
    public String A03 = "";
    public String A05 = "";
    public String A0A = "";
    public String A02 = "";
    public String A06 = "";
    public String A04 = "";
    public String A07 = null;
    public boolean A0F = false;

    public AccountRecoveryValidateCodeMethod$Params(String str, String str2, String str3, String str4, boolean z) {
        this.A0C = str;
        this.A09 = str2;
        this.A0D = str3;
        this.A0B = String.valueOf(z);
        this.A08 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A0C);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A03);
        parcel.writeString(this.A05);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A02);
        parcel.writeString(this.A06);
        parcel.writeString(this.A04);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A0F ? 1 : 0);
    }
}
