package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.NRw;

/* loaded from: classes8.dex */
public final class SingleDateSelector implements DateSelector {
    public static final Parcelable.Creator CREATOR = new NRw(88);
    public Long A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.A00);
    }
}
