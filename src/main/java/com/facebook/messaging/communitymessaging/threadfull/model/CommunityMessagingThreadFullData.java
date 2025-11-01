package com.facebook.messaging.communitymessaging.threadfull.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C2N6;

/* loaded from: classes6.dex */
public final class CommunityMessagingThreadFullData implements Parcelable {
    public static volatile Uri A07;
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(61);
    public long A00;
    public long A01;
    public Uri A02;
    public String A03;
    public Set A04;
    public boolean A05;
    public boolean A06;

    public Uri A00() {
        if (this.A04.contains("channelImageUri")) {
            return this.A02;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    Uri uri = Uri.EMPTY;
                    C24750yX.A0D(uri);
                    A07 = uri;
                }
            }
        }
        return A07;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityMessagingThreadFullData) {
                CommunityMessagingThreadFullData communityMessagingThreadFullData = (CommunityMessagingThreadFullData) obj;
                if (this.A05 != communityMessagingThreadFullData.A05 || this.A06 != communityMessagingThreadFullData.A06 || !C24750yX.areEqual(A00(), communityMessagingThreadFullData.A00()) || !C24750yX.areEqual(this.A03, communityMessagingThreadFullData.A03) || this.A00 != communityMessagingThreadFullData.A00 || this.A01 != communityMessagingThreadFullData.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A01(C2N6.A04(this.A03, C2N6.A04(A00(), C2N6.A02(C2N6.A05(this.A05), this.A06))), this.A00), this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        Uri uri = this.A02;
        if (uri == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(uri, i);
        }
        parcel.writeString(this.A03);
        parcel.writeLong(this.A00);
        parcel.writeLong(this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
