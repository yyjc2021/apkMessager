package com.facebook.messaging.accountswitch.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p000X.C24750yX;
import p000X.HVy;

/* loaded from: classes7.dex */
public final class SwitchAccountFetchResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(28);
    public int A00;
    public ArrayList A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        parcel.writeTypedList(this.A01);
    }
}
