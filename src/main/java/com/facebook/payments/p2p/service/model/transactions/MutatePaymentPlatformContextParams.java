package com.facebook.payments.p2p.service.model.transactions;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import p000X.AbstractC44813L6s;
import p000X.C48759NRt;
import p000X.EnumC46590MGy;

/* loaded from: classes9.dex */
public final class MutatePaymentPlatformContextParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(90);
    public EnumC46590MGy A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("mutation", this.A00);
        return AbstractC44813L6s.A0e(stringHelper, this.A01, "platformContextId");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.A00);
        parcel.writeString(this.A01);
    }
}
