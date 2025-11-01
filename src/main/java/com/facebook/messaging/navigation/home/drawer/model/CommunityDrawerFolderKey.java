package com.facebook.messaging.navigation.home.drawer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22358AkJ;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class CommunityDrawerFolderKey extends DrawerFolderKey {
    public static final Parcelable.Creator CREATOR = EIV.A00(45);
    public final long A00;
    public final CommunityMessagingCommunityType A01;
    public final String A02;

    public CommunityDrawerFolderKey(CommunityMessagingCommunityType communityMessagingCommunityType, String str, long j) {
        C24750yX.A0G(str, 2);
        this.A00 = j;
        this.A02 = str;
        this.A01 = communityMessagingCommunityType;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityDrawerFolderKey) {
                CommunityDrawerFolderKey communityDrawerFolderKey = (CommunityDrawerFolderKey) obj;
                if (this.A00 != communityDrawerFolderKey.A00 || !C24750yX.areEqual(this.A02, communityDrawerFolderKey.A02) || this.A01 != communityDrawerFolderKey.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A02, AbstractC22358AkJ.A03(this.A00)) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CommunityDrawerFolderKey(communityId=");
        sbA0k.append(this.A00);
        sbA0k.append(", groupId=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC22351AkC.A00(202));
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A01, i);
    }
}
