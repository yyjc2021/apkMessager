package com.facebook.auth.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.fbservice.results.BaseResult;
import com.facebook.workshared.auth.community.WorkCommunity;
import com.google.common.collect.ImmutableList;
import p000X.L85;

/* loaded from: classes9.dex */
public final class WorkCommunityPeekResult extends BaseResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(45);
    public WorkCommunity A00;
    public ImmutableList A01;
    public boolean A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.fbservice.results.BaseResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.A02 ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeList(this.A01);
    }
}
