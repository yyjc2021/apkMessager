package com.facebook.account.recovery.common.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p000X.AbstractC44815L6u;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public final class AccountRecoverySearchAccountMethodParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(67);
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0E;
    public ArrayList A0F;
    public ArrayList A0G;
    public ArrayList A0H;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public String A04 = "";
    public String A0A = "";
    public String A0B = "";
    public String A0C = "messenger";
    public ArrayList A0I = null;
    public String A0D = null;

    public AccountRecoverySearchAccountMethodParams(String str, String str2, String str3, String str4) {
        this.A0E = str;
        this.A06 = str2;
        this.A07 = str3;
        this.A02 = str4;
        AbstractC44815L6u.A16(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A0E);
        parcel.writeString(this.A04);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A02);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0C);
        parcel.writeStringList(this.A0I);
        parcel.writeString(this.A0D);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A01);
        parcel.writeStringList(this.A0F);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeStringList(this.A0H);
        parcel.writeStringList(this.A0G);
        parcel.writeString(this.A03);
        parcel.writeString(this.A05);
    }
}
