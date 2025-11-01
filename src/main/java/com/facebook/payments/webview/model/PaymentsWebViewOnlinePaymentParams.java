package com.facebook.payments.webview.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.ECK;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PaymentsWebViewOnlinePaymentParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(53);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    public PaymentsWebViewOnlinePaymentParams(String str, String str2, String str3, String str4, String str5, boolean z) {
        this.A00 = str;
        C2N6.A07(str2, "failureDismissUrl");
        this.A01 = str2;
        C2N6.A07(str3, "httpMethod");
        this.A02 = str3;
        C2N6.A07(str4, "redirectUrl");
        this.A03 = str4;
        this.A04 = "";
        C2N6.A07(str5, "successDismissUrl");
        this.A05 = str5;
        this.A06 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PaymentsWebViewOnlinePaymentParams) {
                PaymentsWebViewOnlinePaymentParams paymentsWebViewOnlinePaymentParams = (PaymentsWebViewOnlinePaymentParams) obj;
                if (!C24750yX.areEqual(this.A00, paymentsWebViewOnlinePaymentParams.A00) || !C24750yX.areEqual(this.A01, paymentsWebViewOnlinePaymentParams.A01) || !C24750yX.areEqual(this.A02, paymentsWebViewOnlinePaymentParams.A02) || !C24750yX.areEqual(this.A03, paymentsWebViewOnlinePaymentParams.A03) || !C24750yX.areEqual(this.A04, paymentsWebViewOnlinePaymentParams.A04) || !C24750yX.areEqual(this.A05, paymentsWebViewOnlinePaymentParams.A05) || this.A06 != paymentsWebViewOnlinePaymentParams.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))))), this.A06);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ECK.A1N(parcel, this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A06 ? 1 : 0);
    }
}
