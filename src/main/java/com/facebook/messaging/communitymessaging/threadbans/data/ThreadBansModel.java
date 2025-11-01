package com.facebook.messaging.communitymessaging.threadbans.data;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0JW;
import p000X.C22441Alg;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ThreadBansModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(60);
    public int A00 = 0;

    public ThreadBansModel() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ThreadBansModel) && this.A00 == ((ThreadBansModel) obj).A00);
    }

    public int hashCode() {
        return this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
    }
}
