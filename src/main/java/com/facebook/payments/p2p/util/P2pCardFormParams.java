package com.facebook.payments.p2p.util;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.paymentmethods.cardform.CardFormCommonParams;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.google.common.base.Preconditions;
import p000X.C44888LAh;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class P2pCardFormParams implements CardFormParams {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(0);
    public CardFormCommonParams A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    /* JADX WARN: Removed duplicated region for block: B:15:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public P2pCardFormParams(CardFormCommonParams cardFormCommonParams, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        if (z3) {
            z5 = cardFormCommonParams.fbPaymentCard != null;
        }
        Preconditions.checkArgument(z5);
        this.A02 = null;
        this.A04 = str;
        this.A01 = null;
        this.A03 = null;
        this.A05 = false;
        this.A00 = cardFormCommonParams;
        this.A08 = z3;
        this.A09 = z4;
        this.A07 = z2;
        this.A06 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.facebook.payments.paymentmethods.cardform.CardFormParams
    public CardFormCommonParams AeC() {
        return this.A00;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
    }
}
