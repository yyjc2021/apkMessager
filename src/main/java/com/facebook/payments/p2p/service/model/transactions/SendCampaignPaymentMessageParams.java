package com.facebook.payments.p2p.service.model.transactions;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC44813L6s;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class SendCampaignPaymentMessageParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(92);
    public ImmutableList A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("recipientIds", this.A00);
        stringHelper.add("campaignName", this.A01);
        stringHelper.add("externalRequestId", this.A02);
        return AbstractC44813L6s.A0e(stringHelper, this.A03, "message");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
