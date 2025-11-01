package com.facebook.messaging.navigation.home.drawer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import p000X.AbstractC93764aE;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes4.dex */
public final class SpecialDrawerFolderKey extends DrawerFolderKey {
    public static final Parcelable.Creator CREATOR = new EIV(52);
    public Integer A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof SpecialDrawerFolderKey) && this.A00 == ((SpecialDrawerFolderKey) obj).A00);
    }

    public int hashCode() {
        return (-1841095125) + this.A00.intValue();
    }

    public String toString() {
        return AbstractC93764aE.A0b("SpecialDrawerFolderKey(folderType=", this.A00 != null ? "MARKETPLACE" : StrictModeDI.empty);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString("MARKETPLACE");
    }
}
