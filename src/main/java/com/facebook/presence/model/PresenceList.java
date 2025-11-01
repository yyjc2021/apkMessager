package com.facebook.presence.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import p000X.C186178pZ;
import p000X.C18O;

/* loaded from: classes4.dex */
public final class PresenceList implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(75);
    public final ImmutableList A00;

    public PresenceList(Parcel parcel) {
        this.A00 = ImmutableList.copyOf((Collection) C18O.A0p(parcel, PresenceItem.class));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.A00);
    }

    public PresenceList(ImmutableList immutableList) {
        this.A00 = immutableList;
    }
}
