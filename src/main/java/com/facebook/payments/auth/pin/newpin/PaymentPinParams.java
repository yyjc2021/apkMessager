package com.facebook.payments.auth.pin.newpin;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.auth.pin.model.FbpayPin;
import com.facebook.payments.auth.pin.model.PaymentPin;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import p000X.AbstractC44813L6s;
import p000X.C48205Mvu;
import p000X.C51T;
import p000X.EnumC46577MGe;
import p000X.L8J;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PaymentPinParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(51);
    public float A00;
    public Intent A01;
    public Bundle A02;
    public Bundle A03;
    public FbpayPin A04;
    public PaymentPin A05;
    public EnumC46577MGe A06;
    public EnumC46577MGe A07;
    public PaymentsDecoratorParams A08;
    public PaymentsLoggingSessionData A09;
    public PaymentItemType A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public boolean A0F;
    public boolean A0G;

    public PaymentPinParams(C48205Mvu c48205Mvu) {
        EnumC46577MGe enumC46577MGe = c48205Mvu.A06;
        Preconditions.checkNotNull(enumC46577MGe);
        this.A06 = enumC46577MGe;
        PaymentsDecoratorParams paymentsDecoratorParams = c48205Mvu.A08;
        Preconditions.checkNotNull(paymentsDecoratorParams);
        this.A08 = paymentsDecoratorParams;
        EnumC46577MGe enumC46577MGe2 = EnumC46577MGe.A02;
        PaymentPin paymentPin = c48205Mvu.A05;
        this.A05 = enumC46577MGe == enumC46577MGe2 ? (PaymentPin) MoreObjects.firstNonNull(paymentPin, PaymentPin.A00) : paymentPin;
        this.A01 = c48205Mvu.A01;
        this.A0E = c48205Mvu.A0E;
        this.A0G = c48205Mvu.A0G;
        this.A00 = c48205Mvu.A00;
        this.A0F = c48205Mvu.A0F;
        this.A09 = c48205Mvu.A09;
        this.A0A = c48205Mvu.A0A;
        this.A02 = c48205Mvu.A02;
        this.A0D = c48205Mvu.A0D;
        EnumC46577MGe enumC46577MGe3 = c48205Mvu.A07;
        this.A07 = enumC46577MGe3 != null ? enumC46577MGe3 : enumC46577MGe;
        this.A04 = c48205Mvu.A04;
        this.A0C = c48205Mvu.A0C;
        this.A03 = c48205Mvu.A03;
        this.A0B = c48205Mvu.A0B;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public C48205Mvu A00() {
        C48205Mvu c48205Mvu = new C48205Mvu(this.A06);
        c48205Mvu.A08 = this.A08;
        c48205Mvu.A05 = this.A05;
        c48205Mvu.A01 = this.A01;
        c48205Mvu.A0E = this.A0E;
        c48205Mvu.A0G = this.A0G;
        c48205Mvu.A0F = this.A0F;
        c48205Mvu.A00 = this.A00;
        c48205Mvu.A09 = this.A09;
        c48205Mvu.A0A = this.A0A;
        c48205Mvu.A02 = this.A02;
        c48205Mvu.A0D = this.A0D;
        c48205Mvu.A07 = this.A07;
        c48205Mvu.A04 = this.A04;
        String str = this.A0C;
        Bundle bundle = this.A03;
        c48205Mvu.A0C = str;
        c48205Mvu.A03 = bundle;
        c48205Mvu.A0B = this.A0B;
        return c48205Mvu;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("mPinAction", this.A06);
        stringHelper.add("mPaymentsDecoratorParams", this.A08);
        stringHelper.add("mPaymentPin", this.A05);
        stringHelper.add("mOnActivityFinishLaunchIntent", this.A01);
        stringHelper.add("mHeaderText", this.A0E);
        stringHelper.add("mShowToolbar", this.A0G);
        stringHelper.add("mShowSkipLink", this.A0F);
        stringHelper.add("mHeaderTextSizePx", this.A00);
        stringHelper.add("mPaymentsLoggingSessionData", this.A09);
        stringHelper.add("mPaymentItemType", this.A0A);
        stringHelper.add("mApiFbPayParams", this.A02);
        stringHelper.add("mHeaderSubtitleText", this.A0D);
        stringHelper.add("mUserIntentPinAction", this.A07);
        stringHelper.add("mFbpayPin", this.A04);
        stringHelper.add("mFbPayAuthMethodType", this.A0C);
        stringHelper.add("mFbPayAuthMethodArgs", this.A03);
        return AbstractC44813L6s.A0e(stringHelper, this.A0B, "mAuthFlowContentParams");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C51T.A0F(parcel, this.A06);
        parcel.writeParcelable(this.A08, i);
        parcel.writeParcelable(this.A05, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A0E);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeFloat(this.A00);
        parcel.writeParcelable(this.A09, i);
        C51T.A0F(parcel, this.A0A);
        parcel.writeBundle(this.A02);
        parcel.writeString(this.A0D);
        C51T.A0F(parcel, this.A07);
        parcel.writeParcelable(this.A04, i);
        parcel.writeString(this.A0C);
        parcel.writeBundle(this.A03);
        parcel.writeString(this.A0B);
    }

    public PaymentPinParams(Bundle bundle, EnumC46577MGe enumC46577MGe, PaymentsDecoratorParams paymentsDecoratorParams, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, String str, String str2, String str3, float f) {
        this.A06 = enumC46577MGe;
        this.A08 = paymentsDecoratorParams;
        EnumC46577MGe[] enumC46577MGeArr = EnumC46577MGe.A00;
        this.A05 = null;
        this.A01 = null;
        this.A0E = str3;
        this.A0G = true;
        this.A00 = f;
        this.A0F = false;
        this.A09 = paymentsLoggingSessionData;
        this.A0A = paymentItemType;
        this.A02 = bundle;
        this.A0D = str2;
        this.A07 = enumC46577MGe;
        this.A04 = null;
        this.A0C = "PIN";
        this.A03 = null;
        this.A0B = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
