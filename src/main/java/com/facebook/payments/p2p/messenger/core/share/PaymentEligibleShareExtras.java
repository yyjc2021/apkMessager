package com.facebook.payments.p2p.messenger.core.share;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.p2p.model.Amount;
import com.google.common.base.MoreObjects;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class PaymentEligibleShareExtras implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(40);
    public int A00;
    public int A01;
    public long A02;
    public Amount A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("maxRecipients", this.A01);
        stringHelper.add("shareCamption", this.A06);
        stringHelper.add("qpEntryPoint", this.A05);
        stringHelper.add("amount", this.A03);
        stringHelper.add("campaignName", this.A04);
        stringHelper.add("addCardFlowType", this.A00);
        stringHelper.add("incentivesTransferId", this.A02);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01);
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A02);
    }
}
