package com.facebook.stickers.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p000X.C24750yX;
import p000X.C51248OoS;

/* loaded from: classes10.dex */
public final class StickerTag implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(8);
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A03});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A04);
    }
}
