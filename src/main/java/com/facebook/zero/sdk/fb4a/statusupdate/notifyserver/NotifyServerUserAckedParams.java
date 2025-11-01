package com.facebook.zero.sdk.fb4a.statusupdate.notifyserver;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC44811L6q;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class NotifyServerUserAckedParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(2);
    public String A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return hashCode();
    }

    public boolean equals(Object obj) {
        if (obj instanceof NotifyServerUserAckedParams) {
            return this.A00.equals(((NotifyServerUserAckedParams) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC44811L6q.A01(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
    }
}
