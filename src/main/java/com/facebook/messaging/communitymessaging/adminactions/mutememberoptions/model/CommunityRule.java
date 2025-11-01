package com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18O;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class CommunityRule extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(2);
    public long A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityRule) {
                CommunityRule communityRule = (CommunityRule) obj;
                if (!C24750yX.areEqual(this.A02, communityRule.A02) || !C24750yX.areEqual(this.A01, communityRule.A01) || this.A00 != communityRule.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC93734aB.A03(this.A02) + C18P.A05(this.A01)) * 31) + C18O.A00(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeLong(this.A00);
    }
}
