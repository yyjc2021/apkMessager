package com.facebook.messaging.communitymessaging.communitylistmanagement.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import p000X.AbstractC165597oP;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class CommunityItem extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(16);
    public boolean A00;
    public final CommunityItemIcon A01;
    public final CommunityItemKey A02;
    public final CommunityMessagingCommunityType A03;
    public final String A04;

    public CommunityItem(CommunityItemIcon communityItemIcon, CommunityItemKey communityItemKey, CommunityMessagingCommunityType communityMessagingCommunityType, String str, boolean z) {
        C18P.A1J(communityItemKey, str);
        this.A02 = communityItemKey;
        this.A01 = communityItemIcon;
        this.A04 = str;
        this.A00 = z;
        this.A03 = communityMessagingCommunityType;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityItem) {
                CommunityItem communityItem = (CommunityItem) obj;
                if (!C24750yX.areEqual(this.A02, communityItem.A02) || !C24750yX.areEqual(this.A01, communityItem.A01) || !C24750yX.areEqual(this.A04, communityItem.A04) || this.A00 != communityItem.A00 || this.A03 != communityItem.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass001.A04(this.A04, (C18N.A06(this.A02) + AnonymousClass001.A00(this.A01)) * 31), this.A00) + AbstractC93734aB.A02(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CommunityItem(key=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC165597oP.A00(114));
        sbA0k.append(this.A01);
        sbA0k.append(", title=");
        sbA0k.append(this.A04);
        sbA0k.append(", isHidden=");
        sbA0k.append(this.A00);
        sbA0k.append(", type=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        this.A02.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A00 ? 1 : 0);
        parcel.writeParcelable(this.A03, i);
    }
}
