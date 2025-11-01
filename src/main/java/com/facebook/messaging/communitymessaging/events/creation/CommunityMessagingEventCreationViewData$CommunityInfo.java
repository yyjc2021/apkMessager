package com.facebook.messaging.communitymessaging.events.creation;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class CommunityMessagingEventCreationViewData$CommunityInfo extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(20);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityMessagingEventCreationViewData$CommunityInfo) {
                CommunityMessagingEventCreationViewData$CommunityInfo communityMessagingEventCreationViewData$CommunityInfo = (CommunityMessagingEventCreationViewData$CommunityInfo) obj;
                if (!C24750yX.areEqual(this.A01, communityMessagingEventCreationViewData$CommunityInfo.A01) || !C24750yX.areEqual(this.A00, communityMessagingEventCreationViewData$CommunityInfo.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, AbstractC93734aB.A03(this.A01));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
    }
}
