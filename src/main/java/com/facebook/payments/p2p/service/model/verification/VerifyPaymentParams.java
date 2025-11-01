package com.facebook.payments.p2p.service.model.verification;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.p2p.model.verification.UserInput;
import com.google.common.base.MoreObjects;
import p000X.AbstractC44813L6s;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class VerifyPaymentParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(98);
    public UserInput A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("transfer_id", this.A03);
        stringHelper.add("submitted_screen", this.A02);
        stringHelper.add("user_input", this.A00);
        stringHelper.add("csc", this.A01);
        return AbstractC44813L6s.A0e(stringHelper, this.A04, "userid");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeString(this.A04);
        parcel.writeParcelable(this.A00, 0);
    }
}
