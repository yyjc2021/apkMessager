package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18O;
import p000X.C2N6;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class NewFriendBumpThreadData implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(45);
    public long A00;
    public boolean A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NewFriendBumpThreadData) {
                NewFriendBumpThreadData newFriendBumpThreadData = (NewFriendBumpThreadData) obj;
                if (this.A00 != newFriendBumpThreadData.A00 || this.A01 != newFriendBumpThreadData.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C18O.A00(this.A00) + 31, this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
