package com.facebook.messaging.montage.model.art;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Preconditions;
import p000X.AbstractC33177FlE;
import p000X.AbstractC33178FlF;
import p000X.EDQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class CompositionInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(92);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public Integer A0B;
    public Integer A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;

    public CompositionInfo(Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        Preconditions.checkNotNull(num2);
        this.A0C = num2;
        Preconditions.checkNotNull(num);
        this.A0B = num;
        this.A0D = str == null ? "" : str;
        this.A00 = i;
        this.A05 = i6;
        this.A0E = str2;
        this.A07 = i8;
        this.A06 = i7;
        this.A09 = i10;
        this.A0L = str8;
        this.A0A = i11;
        this.A0K = str7;
        this.A0F = str3;
        this.A0I = null;
        this.A0J = str6;
        this.A0G = str4;
        this.A0H = str5;
        this.A08 = i9;
        this.A01 = i2;
        this.A02 = i3;
        this.A03 = i4;
        this.A04 = i5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(AbstractC33178FlF.A00(this.A0C));
        parcel.writeString(AbstractC33177FlE.A00(this.A0B));
        parcel.writeInt(this.A00);
        parcel.writeString(this.A0E);
        parcel.writeInt(this.A05);
        parcel.writeInt(this.A06);
        parcel.writeInt(this.A07);
        parcel.writeInt(this.A09);
        parcel.writeString(this.A0L);
        parcel.writeInt(this.A0A);
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0H);
        parcel.writeInt(this.A08);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A04);
    }
}
