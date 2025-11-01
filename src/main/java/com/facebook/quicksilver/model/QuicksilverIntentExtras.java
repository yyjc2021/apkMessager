package com.facebook.quicksilver.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C44839L7x;
import p000X.MJ1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class QuicksilverIntentExtras implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(38);
    public int A00;
    public MJ1 A01;
    public ImmutableList A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;

    public QuicksilverIntentExtras(MJ1 mj1, ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.A0F = str13;
        this.A0M = str20;
        this.A01 = mj1;
        this.A08 = str6;
        this.A0K = str18;
        this.A02 = immutableList;
        this.A0B = str9;
        this.A0G = str14;
        this.A0R = z5;
        this.A0T = z7;
        this.A00 = i;
        this.A0P = z3;
        this.A0Q = z4;
        this.A0O = z2;
        this.A0N = z;
        this.A0S = z6;
        this.A04 = str2;
        this.A05 = str3;
        this.A06 = str4;
        this.A09 = str7;
        this.A0J = str17;
        this.A0E = str12;
        this.A0D = str11;
        this.A0A = str8;
        this.A07 = str5;
        this.A03 = str;
        this.A0I = str16;
        this.A0C = str10;
        this.A0H = str15;
        this.A0L = str19;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0M);
        parcel.writeSerializable(this.A01);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0K);
        ImmutableList immutableList = this.A02;
        parcel.writeStringList(immutableList == null ? null : AnonymousClass001.A0v(immutableList));
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0G);
        parcel.writeString(String.valueOf(this.A0R));
        parcel.writeInt(this.A00);
        parcel.writeString(String.valueOf(this.A0T));
        parcel.writeString(String.valueOf(this.A0P));
        parcel.writeString(String.valueOf(this.A0Q));
        parcel.writeString(String.valueOf(this.A0O));
        parcel.writeString(String.valueOf(this.A0N));
        parcel.writeString(String.valueOf(this.A0S));
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A07);
        parcel.writeString(this.A03);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0L);
    }
}
