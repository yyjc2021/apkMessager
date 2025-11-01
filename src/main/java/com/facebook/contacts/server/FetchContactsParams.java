package com.facebook.contacts.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableSet;
import p000X.AbstractC29301Ir;
import p000X.C51270Op4;

/* loaded from: classes5.dex */
public final class FetchContactsParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51270Op4(57);
    public ImmutableSet A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(AbstractC29301Ir.A02(this.A00));
    }
}
