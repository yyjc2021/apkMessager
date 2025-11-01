package com.facebook.payments.p2p.messenger.utils.sync.delta;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class PaymentsPrefetchedSyncData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(41);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return MoreObjects.toStringHelper(PaymentsPrefetchedSyncData.class).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }
}
