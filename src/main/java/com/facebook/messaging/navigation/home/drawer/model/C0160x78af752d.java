package com.facebook.messaging.navigation.home.drawer.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93764aE;
import p000X.C24750yX;
import p000X.EIV;
import p000X.HM5;

/* renamed from: com.facebook.messaging.navigation.home.drawer.model.CommunityChatsHomeDrawerFolderKey$CommunityCreationDrawerFolderKey */
/* loaded from: classes7.dex */
public final class C0160x78af752d extends DrawerFolderKey implements HM5 {
    public static final Parcelable.Creator CREATOR = EIV.A00(43);
    public final String A00;

    public C0160x78af752d(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C0160x78af752d) && C24750yX.areEqual(this.A00, ((C0160x78af752d) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("CommunityCreationDrawerFolderKey(communityCreationDrawerFolderKey=", this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
    }
}
