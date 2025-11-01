package com.facebook.messaging.communitymessaging.pausechat.pausecommunitybottomsheet;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C2N6;

/* loaded from: classes6.dex */
public final class PausedCommunityBottomSheetModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(58);
    public String A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof PausedCommunityBottomSheetModel) && C24750yX.areEqual(this.A00, ((PausedCommunityBottomSheetModel) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
    }
}
