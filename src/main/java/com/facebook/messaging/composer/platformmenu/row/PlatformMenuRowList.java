package com.facebook.messaging.composer.platformmenu.row;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class PlatformMenuRowList implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(68);
    public List A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeList(this.A00);
    }
}
