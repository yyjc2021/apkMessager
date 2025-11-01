package com.facebook.messaging.wellbeing.selfremediation.block.group.groupwarning;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class WarningBottomSheetParam extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(96);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
