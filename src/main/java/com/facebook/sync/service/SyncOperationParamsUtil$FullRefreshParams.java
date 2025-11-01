package com.facebook.sync.service;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.sync.analytics.FullRefreshReason;
import p000X.C51248OoS;

/* loaded from: classes7.dex */
public final class SyncOperationParamsUtil$FullRefreshParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51248OoS(49);
    public FullRefreshReason A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A01);
    }
}
