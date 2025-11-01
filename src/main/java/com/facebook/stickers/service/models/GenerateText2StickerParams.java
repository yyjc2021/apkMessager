package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC93754aD;
import p000X.C24750yX;
import p000X.C51248OoS;

/* loaded from: classes9.dex */
public final class GenerateText2StickerParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51248OoS(31);
    public ImmutableList A00;
    public Long A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeLong(AbstractC93754aD.A0A(this.A01));
        ImmutableList immutableListM410of = this.A00;
        if (immutableListM410of == null) {
            immutableListM410of = ImmutableList.m410of();
        }
        parcel.writeStringList(immutableListM410of);
        String str = this.A03;
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
        String str2 = this.A04;
        parcel.writeString(str2 != null ? str2 : "");
    }
}
