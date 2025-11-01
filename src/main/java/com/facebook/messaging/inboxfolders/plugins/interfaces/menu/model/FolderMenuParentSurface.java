package com.facebook.messaging.inboxfolders.plugins.interfaces.menu.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93764aE;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes7.dex */
public final class FolderMenuParentSurface implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(54);
    public String A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof FolderMenuParentSurface) && C24750yX.areEqual(this.A00, ((FolderMenuParentSurface) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("FolderMenuParentSurface(folderMenuParentSurface=", this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }
}
