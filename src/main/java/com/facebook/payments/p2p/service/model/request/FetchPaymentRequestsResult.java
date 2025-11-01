package com.facebook.payments.p2p.service.model.request;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import java.util.ArrayList;
import p000X.AbstractC44813L6s;
import p000X.C48759NRt;
import p000X.NQ3;

/* loaded from: classes9.dex */
public final class FetchPaymentRequestsResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(80);
    public ArrayList A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return AbstractC44813L6s.A0e(MoreObjects.toStringHelper(this), this.A00, "paymentRequests");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        NQ3.A0A(parcel, this.A00);
    }
}
