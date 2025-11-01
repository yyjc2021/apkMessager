package com.facebook.payments.p2p.service.model.eligibility;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import com.google.common.base.MoreObjects;
import p000X.AbstractC44813L6s;
import p000X.C48759NRt;
import p000X.EnumC28211Dd;

/* loaded from: classes9.dex */
public final class FetchP2PSendEligibilityParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(69);
    public EnumC28211Dd A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("dataFreshnessParam", this.A00);
        return AbstractC44813L6s.A0e(stringHelper, this.A01, AsyncBroadcastReceiverObserver.RECEIVER);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.A00);
        parcel.writeString(this.A01);
    }
}
