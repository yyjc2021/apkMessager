package com.facebook.messaging.communitymessaging.unread.calculator.count;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C22441Alg;
import p000X.C2N6;

/* loaded from: classes4.dex */
public final class CommunityItemsDataFetcherUnreadCounts implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C22441Alg(62);
    public final int A00;
    public final int A01;
    public final boolean A02;
    public final boolean A03;

    public CommunityItemsDataFetcherUnreadCounts(Parcel parcel) {
        getClass().getClassLoader();
        this.A02 = AnonymousClass001.A1P(parcel.readInt(), 1);
        this.A00 = parcel.readInt();
        this.A03 = parcel.readInt() == 1;
        this.A01 = parcel.readInt();
    }

    public CommunityItemsDataFetcherUnreadCounts(boolean z, int i, int i2) {
        this.A02 = z;
        this.A00 = i;
        this.A03 = false;
        this.A01 = i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityItemsDataFetcherUnreadCounts) {
                CommunityItemsDataFetcherUnreadCounts communityItemsDataFetcherUnreadCounts = (CommunityItemsDataFetcherUnreadCounts) obj;
                if (this.A02 != communityItemsDataFetcherUnreadCounts.A02 || this.A00 != communityItemsDataFetcherUnreadCounts.A00 || this.A03 != communityItemsDataFetcherUnreadCounts.A03 || this.A01 != communityItemsDataFetcherUnreadCounts.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A02((C2N6.A05(this.A02) * 31) + this.A00, this.A03) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A01);
    }
}
