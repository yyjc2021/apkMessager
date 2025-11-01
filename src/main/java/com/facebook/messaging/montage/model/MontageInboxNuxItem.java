package com.facebook.messaging.montage.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class MontageInboxNuxItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(83);
    public ImmutableList A00;
    public boolean A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeList(this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
