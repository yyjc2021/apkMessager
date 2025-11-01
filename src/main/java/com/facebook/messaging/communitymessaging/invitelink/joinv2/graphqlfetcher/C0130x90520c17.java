package com.facebook.messaging.communitymessaging.invitelink.joinv2.graphqlfetcher;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0JW;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;

/* renamed from: com.facebook.messaging.communitymessaging.invitelink.joinv2.graphqlfetcher.JoinSheetCommunityDataGraphQlFetcher$JoinSheetGraphQlCommunityData */
/* loaded from: classes6.dex */
public final class C0130x90520c17 extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(25);
    public int A00;
    public int A01;
    public int A02;
    public String A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0130x90520c17) {
                C0130x90520c17 c0130x90520c17 = (C0130x90520c17) obj;
                if (this.A02 != c0130x90520c17.A02 || !C24750yX.areEqual(this.A03, c0130x90520c17.A03) || this.A00 != c0130x90520c17.A00 || this.A01 != c0130x90520c17.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((this.A02 * 31) + C18P.A05(this.A03)) * 31) + this.A00) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
