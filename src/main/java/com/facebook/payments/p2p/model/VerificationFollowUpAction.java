package com.facebook.payments.p2p.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import p000X.AbstractC44813L6s;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class VerificationFollowUpAction implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(55);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("actionType", this.A02);
        stringHelper.add("actionText", this.A01);
        stringHelper.add("actionUrl", this.A03);
        return AbstractC44813L6s.A0e(stringHelper, this.A00, "actionButtonText");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A00);
    }
}
