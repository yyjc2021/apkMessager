package com.facebook.presence.note.models;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C44839L7x;

/* loaded from: classes6.dex */
public final class ParcelableNoteWithUserListWrapper extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(4);
    public List A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ParcelableNoteWithUserListWrapper) && C24750yX.areEqual(this.A00, ((ParcelableNoteWithUserListWrapper) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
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
