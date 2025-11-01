package com.facebook.payments.p2p.service.model.transactions;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class FetchMoreTransactionsResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(85);
    public ImmutableList A00;
    public boolean A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
