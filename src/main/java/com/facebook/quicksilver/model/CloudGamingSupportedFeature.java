package com.facebook.quicksilver.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C44839L7x;
import p000X.EnumC46629MIl;

/* loaded from: classes9.dex */
public final class CloudGamingSupportedFeature implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(37);
    public EnumC46629MIl A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CloudGamingSupportedFeature) && ((CloudGamingSupportedFeature) obj).A00 == this.A00);
    }

    public int hashCode() {
        EnumC46629MIl enumC46629MIl = this.A00;
        C24750yX.A0F(enumC46629MIl);
        return enumC46629MIl.ordinal();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        EnumC46629MIl enumC46629MIl = this.A00;
        C24750yX.A0F(enumC46629MIl);
        C18N.A1D(parcel, enumC46629MIl);
    }
}
