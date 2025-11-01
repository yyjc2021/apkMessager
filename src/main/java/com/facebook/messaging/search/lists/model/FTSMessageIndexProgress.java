package com.facebook.messaging.search.lists.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.EGL;

/* loaded from: classes4.dex */
public final class FTSMessageIndexProgress implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EGL(73);
    public int A00;
    public int A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FTSMessageIndexProgress) {
                FTSMessageIndexProgress fTSMessageIndexProgress = (FTSMessageIndexProgress) obj;
                if (this.A00 != fTSMessageIndexProgress.A00 || this.A01 != fTSMessageIndexProgress.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.A00 + 31) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
