package com.facebook.payments.p2p.service.model.transactions;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import p000X.C48759NRt;
import p000X.MJ0;

/* loaded from: classes9.dex */
public final class FetchTransactionListParams implements Parcelable {
    public static final MJ0 A02 = MJ0.ALL;
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(87);
    public int A00;
    public MJ0 A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("transactionsQueryType", this.A01);
        stringHelper.add("maxTransactionsToFetch", this.A00);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.A01);
        parcel.writeInt(this.A00);
    }
}
