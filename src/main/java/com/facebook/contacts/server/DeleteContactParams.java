package com.facebook.contacts.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.contacts.graphql.Contact;
import p000X.C51270Op4;

/* loaded from: classes5.dex */
public final class DeleteContactParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51270Op4(54);
    public Contact A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, 0);
    }
}
