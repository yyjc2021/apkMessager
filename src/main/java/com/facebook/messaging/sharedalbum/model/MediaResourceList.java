package com.facebook.messaging.sharedalbum.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.GUZ;

/* loaded from: classes6.dex */
public final class MediaResourceList extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new GUZ(34);
    public final List A00;

    public MediaResourceList(List list) {
        this.A00 = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A00);
        while (itA12.hasNext()) {
            AbstractC22356AkH.A14(parcel, itA12, i);
        }
    }
}
