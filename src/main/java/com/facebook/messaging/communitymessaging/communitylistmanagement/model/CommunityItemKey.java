package com.facebook.messaging.communitymessaging.communitylistmanagement.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class CommunityItemKey extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(17);
    public long A00;
    public String A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityItemKey) {
                CommunityItemKey communityItemKey = (CommunityItemKey) obj;
                if (this.A00 != communityItemKey.A00 || !C24750yX.areEqual(this.A01, communityItemKey.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC22358AkJ.A03(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CommunityItemKey(communityId=");
        sbA0k.append(this.A00);
        sbA0k.append(", groupId=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A01);
    }
}
