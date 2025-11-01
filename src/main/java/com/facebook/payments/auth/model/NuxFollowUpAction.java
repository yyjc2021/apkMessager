package com.facebook.payments.auth.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import p000X.C24750yX;
import p000X.L8J;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuxFollowUpAction implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    static {
        NuxFollowUpAction nuxFollowUpAction = new NuxFollowUpAction();
        nuxFollowUpAction.A02 = false;
        nuxFollowUpAction.A03 = false;
        nuxFollowUpAction.A01 = false;
        nuxFollowUpAction.A00 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CREATOR = L8J.A00(46);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("mShowFingerprintNux", this.A02);
        stringHelper.add("mShowPinNux", this.A03);
        stringHelper.add("mShowCardAddedNux", this.A01);
        stringHelper.add("mIsPinPresent", this.A00);
        return C24750yX.A03(stringHelper);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A00 ? 1 : 0);
    }
}
