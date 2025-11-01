package com.facebook.messaging.communitymessaging.memberlist.extradata;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.C18N;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.CL8;

/* loaded from: classes6.dex */
public final class CommunityTabInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(28);
    public int A00;
    public List A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A01);
        while (itA12.hasNext()) {
            C18N.A1D(parcel, (CL8) itA12.next());
        }
    }
}
