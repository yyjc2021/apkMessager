package com.facebook.structuredsurvey.api;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p000X.C51248OoS;

/* loaded from: classes10.dex */
public final class ParcelableStringArrayList extends ArrayList<String> implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(43);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this);
    }
}
