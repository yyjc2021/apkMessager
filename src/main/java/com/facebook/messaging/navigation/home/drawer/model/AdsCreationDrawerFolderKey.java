package com.facebook.messaging.navigation.home.drawer.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EIV;
import p000X.EnumC28011By;

/* loaded from: classes7.dex */
public final class AdsCreationDrawerFolderKey extends DrawerFolderKey {
    public static final Parcelable.Creator CREATOR = EIV.A00(40);
    public EnumC28011By A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof AdsCreationDrawerFolderKey) && this.A00 == ((AdsCreationDrawerFolderKey) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AdsCreationDrawerFolderKey(folderName=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this.A00);
    }
}
