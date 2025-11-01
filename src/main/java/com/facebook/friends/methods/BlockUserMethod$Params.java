package com.facebook.friends.methods;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AbstractC44810L6p;
import p000X.Pi2;

/* loaded from: classes10.dex */
public final class BlockUserMethod$Params implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(89);
    public long A00;
    public long A01;
    public Pi2 A02;
    public List A03;
    public boolean A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A01);
        parcel.writeString(this.A02.name().toLowerCase());
        boolean z = this.A04;
        parcel.writeBooleanArray(new boolean[]{z});
        if (z) {
            parcel.writeStringList(this.A03);
        } else {
            parcel.writeLong(this.A00);
        }
    }
}
