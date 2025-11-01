package com.facebook.payments.p2p.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C45672LiD;
import p000X.C48759NRt;
import p000X.NQ3;

/* loaded from: classes9.dex */
public final class P2pPromotionScreenInfoParcelable implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(48);
    public C45672LiD A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        NQ3.A09(parcel, this.A00);
    }
}
