package com.facebook.smartcapture.facetracker;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C44839L7x;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class FbTrackerProvider implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(83);
    public String A00 = "standalone";

    public FbTrackerProvider() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }
}
