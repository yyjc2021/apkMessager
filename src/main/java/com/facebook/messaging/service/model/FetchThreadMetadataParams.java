package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableSet;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class FetchThreadMetadataParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(4);
    public ImmutableSet A00;
    public String[] A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("threadKeys", TextUtils.join(", ", this.A00));
        stringHelper.add("fields", TextUtils.join(", ", this.A01));
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableSet immutableSet = this.A00;
        parcel.writeTypedArray((ThreadKey[]) immutableSet.toArray(new ThreadKey[immutableSet.size()]), i);
        parcel.writeStringArray(this.A01);
    }
}
