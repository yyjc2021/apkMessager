package com.facebook.messaging.navigation.home.drawer.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93764aE;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class DiscoverPublicChannelsDrawerFolderKey extends DrawerFolderKey {
    public static final Parcelable.Creator CREATOR = EIV.A00(46);
    public final String A00;

    public DiscoverPublicChannelsDrawerFolderKey(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof DiscoverPublicChannelsDrawerFolderKey) && C24750yX.areEqual(this.A00, ((DiscoverPublicChannelsDrawerFolderKey) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("DiscoverPublicChannelsDrawerFolderKey(discoverPublicChannelsDrawerFolderKey=", this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }
}
