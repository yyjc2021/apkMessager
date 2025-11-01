package com.facebook.messaging.accountswitch.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.HVy;

/* loaded from: classes7.dex */
public final class GetUnseenCountsNotificationResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(27);
    public int A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A00);
    }
}
