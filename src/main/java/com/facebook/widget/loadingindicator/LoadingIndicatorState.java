package com.facebook.widget.loadingindicator;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC44814L6t;
import p000X.C36455HTq;

@Deprecated
/* loaded from: classes9.dex */
public final class LoadingIndicatorState implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(17);
    public int A00;
    public Integer A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC44814L6t.A16(parcel, this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
    }
}
