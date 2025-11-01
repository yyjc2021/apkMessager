package com.facebook.messaging.threadsettings2.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class ThreadSettingsParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(75);
    public int A00;
    public ThreadKey A01;
    public ParcelableSecondaryData A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
    }
}
