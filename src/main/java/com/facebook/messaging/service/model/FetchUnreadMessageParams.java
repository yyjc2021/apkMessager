package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.MoreObjects;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class FetchUnreadMessageParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(6);
    public int A00;
    public ThreadKey A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(FetchThreadParams.class);
        Object obj = this.A01;
        if (obj == null) {
            obj = StrictModeDI.empty;
        }
        stringHelper.add("threadKey", obj);
        stringHelper.add("numToFetch", this.A00);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A00);
    }
}
