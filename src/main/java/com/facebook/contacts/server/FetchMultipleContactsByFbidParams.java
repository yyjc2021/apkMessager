package com.facebook.contacts.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableSet;
import p000X.AbstractC29301Ir;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.EnumC28211Dd;

/* loaded from: classes5.dex */
public final class FetchMultipleContactsByFbidParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(3);
    public final EnumC28211Dd A00;
    public final ImmutableSet A01;

    public FetchMultipleContactsByFbidParams(Parcel parcel) {
        this.A01 = ImmutableSet.A08(C18O.A0p(parcel, UserKey.class));
        this.A00 = EnumC28211Dd.valueOf(parcel.readString());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(AbstractC29301Ir.A02(this.A01));
        parcel.writeString(this.A00.toString());
    }

    public FetchMultipleContactsByFbidParams(EnumC28211Dd enumC28211Dd, ImmutableSet immutableSet) {
        this.A01 = immutableSet;
        this.A00 = enumC28211Dd;
    }
}
