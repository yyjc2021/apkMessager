package com.facebook.payments.p2p.service.model.request;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.MoreObjects;
import p000X.AbstractC44813L6s;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class CreatePaymentRequestParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(76);
    public MediaResource A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("amount", this.A01);
        stringHelper.add("offlineThreadingId", this.A05);
        stringHelper.add("requesteeId", this.A06);
        stringHelper.add("memoText", this.A04);
        stringHelper.add("groupThreadId", this.A03);
        stringHelper.add("themeId", this.A07);
        stringHelper.add("themeKey", this.A08);
        stringHelper.add("giftWrapName", this.A02);
        return AbstractC44813L6s.A0e(stringHelper, this.A00, "mediaResource");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A00, i);
    }
}
