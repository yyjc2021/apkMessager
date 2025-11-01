package com.facebook.bugreporter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.InterfaceC50562OYs;
import p000X.L85;
import p000X.NE8;

/* loaded from: classes9.dex */
public final class ConstBugReporterConfig implements Parcelable, InterfaceC50562OYs {
    public static final Parcelable.Creator CREATOR = L85.A00(68);
    public ImmutableList A00;
    public ImmutableList A01;
    public Boolean A02;
    public Boolean A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;
    public boolean A08;

    @Override // p000X.InterfaceC50562OYs
    public ImmutableList AYa() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50562OYs
    public ImmutableList Aec(NE8 ne8) {
        return this.A01;
    }

    @Override // p000X.InterfaceC50562OYs
    public String Afl() {
        return this.A04;
    }

    @Override // p000X.InterfaceC50562OYs
    public String Aig() {
        return this.A05;
    }

    @Override // p000X.InterfaceC50562OYs
    public String BAF() {
        return this.A06;
    }

    @Override // p000X.InterfaceC50562OYs
    public boolean BAV() {
        return this.A07;
    }

    @Override // p000X.InterfaceC50562OYs
    public boolean BE5() {
        return this.A08;
    }

    @Override // p000X.InterfaceC50562OYs
    public Boolean BWO() {
        return this.A02;
    }

    @Override // p000X.InterfaceC50562OYs
    public Boolean BYz() {
        return this.A03;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.A00);
        parcel.writeTypedList(this.A01);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeByte(this.A02.booleanValue() ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A06);
        parcel.writeByte(this.A03.booleanValue() ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A08 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A07 ? (byte) 1 : (byte) 0);
    }
}
