package com.facebook.payments.p2p.messenger.core.prefs.transactions;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C48759NRt;
import p000X.NQ3;

/* loaded from: classes9.dex */
public final class MessengerPayHistoryLoaderResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(39);
    public ImmutableList A00;
    public ImmutableList A01;
    public boolean A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.A01);
        NQ3.A0A(parcel, this.A00);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
