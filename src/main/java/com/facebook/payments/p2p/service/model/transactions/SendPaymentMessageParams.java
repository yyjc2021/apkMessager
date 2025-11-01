package com.facebook.payments.p2p.service.model.transactions;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.currency.CurrencyAmount;
import com.google.common.base.Preconditions;
import p000X.AbstractC44814L6t;
import p000X.C48209Mvy;
import p000X.C48759NRt;
import p000X.LBG;
import p000X.ML4;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class SendPaymentMessageParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(94);
    public CurrencyAmount A00;
    public LBG A01;
    public ML4 A02;
    public MediaResource A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;

    @Deprecated
    public String A0M;
    public String A0N;
    public boolean A0O;

    public SendPaymentMessageParams(C48209Mvy c48209Mvy) {
        Preconditions.checkNotNull(c48209Mvy.A00);
        AbstractC44814L6t.A1P(c48209Mvy.A0I);
        AbstractC44814L6t.A1P(c48209Mvy.A0G);
        AbstractC44814L6t.A1P(c48209Mvy.A0C);
        this.A00 = c48209Mvy.A00;
        this.A0J = c48209Mvy.A0I;
        this.A0H = c48209Mvy.A0G;
        this.A0B = c48209Mvy.A0B;
        this.A0D = c48209Mvy.A0D;
        this.A0G = c48209Mvy.A0F;
        this.A07 = c48209Mvy.A07;
        this.A04 = c48209Mvy.A04;
        this.A0F = c48209Mvy.A0E;
        this.A0A = c48209Mvy.A0A;
        this.A0C = c48209Mvy.A0C;
        this.A0E = null;
        this.A01 = c48209Mvy.A01;
        this.A0K = null;
        this.A0L = null;
        this.A0I = c48209Mvy.A0H;
        this.A0M = c48209Mvy.A0J;
        this.A0N = c48209Mvy.A0K;
        this.A09 = c48209Mvy.A09;
        this.A03 = c48209Mvy.A03;
        this.A06 = c48209Mvy.A06;
        this.A02 = c48209Mvy.A02;
        this.A08 = c48209Mvy.A08;
        this.A0O = c48209Mvy.A0L;
        this.A05 = c48209Mvy.A05;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A07);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0E);
        parcel.writeSerializable(this.A01);
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0L);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0M);
        parcel.writeString(this.A0N);
        parcel.writeString(this.A09);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A06);
        parcel.writeSerializable(this.A02);
        parcel.writeString(this.A08);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeString(this.A0F);
    }
}
