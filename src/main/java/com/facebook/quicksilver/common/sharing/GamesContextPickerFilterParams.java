package com.facebook.quicksilver.common.sharing;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C24750yX;
import p000X.C44839L7x;

/* loaded from: classes9.dex */
public final class GamesContextPickerFilterParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(33);
    public ImmutableList A00;
    public Integer A01;
    public Integer A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeValue(this.A02);
        parcel.writeValue(this.A01);
        parcel.writeList(this.A00);
        parcel.writeString(this.A03);
    }
}
