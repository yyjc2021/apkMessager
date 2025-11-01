package com.facebook.messaging.montage.model.art;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C51T;
import p000X.C8I3;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class ArtPickerCategory implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(90);
    public final C8I3 A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;

    public ArtPickerCategory(C8I3 c8i3, String str, String str2, String str3, String str4, boolean z, boolean z2) {
        this.A02 = str;
        this.A04 = str2;
        this.A00 = c8i3;
        this.A01 = str3;
        this.A03 = str4;
        this.A05 = z;
        this.A06 = z2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
        C51T.A0F(parcel, this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
    }
}
