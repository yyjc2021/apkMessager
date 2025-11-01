package com.facebook.messaging.inboxfolders.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.CKX;
import p000X.ELt;

/* loaded from: classes7.dex */
public final class FolderEntryPointDataModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(52);
    public final CKX A00;

    public FolderEntryPointDataModel(CKX ckx) {
        C24750yX.A0G(ckx, 1);
        this.A00 = ckx;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof FolderEntryPointDataModel) && this.A00 == ((FolderEntryPointDataModel) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this.A00);
    }
}
