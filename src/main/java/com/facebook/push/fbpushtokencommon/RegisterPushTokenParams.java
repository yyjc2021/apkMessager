package com.facebook.push.fbpushtokencommon;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C44839L7x;

/* loaded from: classes9.dex */
public final class RegisterPushTokenParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(23);
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final long A05;
    public final long A06;
    public final long A07;
    public final ZRParams A08;
    public final Long A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;

    public RegisterPushTokenParams(Parcel parcel) {
        String string = parcel.readString();
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0I = string;
        String string2 = parcel.readString();
        if (string2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0B = string2;
        String string3 = parcel.readString();
        if (string3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0E = string3;
        this.A00 = parcel.readInt();
        this.A02 = parcel.readInt();
        this.A07 = parcel.readLong();
        String string4 = parcel.readString();
        string4.getClass();
        this.A0J = string4;
        this.A03 = parcel.readInt();
        this.A04 = parcel.readInt();
        this.A01 = parcel.readInt();
        this.A0D = parcel.readString();
        this.A06 = parcel.readLong();
        this.A0C = parcel.readString();
        this.A05 = parcel.readLong();
        this.A0A = parcel.readString();
        this.A0F = parcel.readString();
        this.A0H = parcel.readString();
        this.A0G = parcel.readString();
        this.A08 = (ZRParams) AbstractC93744aC.A0d(parcel, ZRParams.class);
        this.A09 = C18O.A0a(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0E);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A02);
        parcel.writeLong(this.A07);
        parcel.writeString(this.A0J);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A0D);
        parcel.writeLong(this.A06);
        parcel.writeString(this.A0C);
        parcel.writeLong(this.A05);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0G);
        parcel.writeParcelable(this.A08, 0);
        parcel.writeLong(AbstractC93754aD.A0A(this.A09));
    }

    public RegisterPushTokenParams(ZRParams zRParams, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, int i2, int i3, int i4, long j, long j2, long j3, boolean z) {
        this.A0I = str;
        this.A0B = str2;
        this.A0E = AbstractC93754aD.A0t(str3);
        this.A00 = i;
        this.A02 = i2;
        this.A07 = j;
        this.A0J = str4;
        this.A03 = i3;
        this.A04 = z ? 1 : 0;
        this.A01 = i4;
        this.A0D = str5;
        this.A06 = j2;
        this.A0C = str6;
        this.A05 = j3;
        this.A0A = null;
        this.A0F = str7;
        this.A0H = str8;
        this.A0G = str9;
        this.A08 = zRParams;
        this.A09 = l;
    }
}
