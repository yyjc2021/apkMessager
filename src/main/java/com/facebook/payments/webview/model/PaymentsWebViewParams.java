package com.facebook.payments.webview.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.logging.PaymentsFlowName;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.NDK;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PaymentsWebViewParams implements Parcelable {
    public static volatile PaymentsLoggingSessionData A08;
    public static volatile PaymentItemType A09;
    public static volatile PaymentsWebViewOnlinePaymentParams A0A;
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(54);
    public PaymentsLoggingSessionData A00;
    public PaymentItemType A01;
    public PaymentsWebViewOnlinePaymentParams A02;
    public Boolean A03;
    public Boolean A04;
    public String A05;
    public Set A06;
    public boolean A07 = false;

    public PaymentsWebViewParams(PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, PaymentsWebViewOnlinePaymentParams paymentsWebViewOnlinePaymentParams, Boolean bool, Boolean bool2, String str, Set set) {
        this.A01 = paymentItemType;
        this.A00 = paymentsLoggingSessionData;
        this.A02 = paymentsWebViewOnlinePaymentParams;
        this.A03 = bool;
        C2N6.A07(str, "titleBarTitle");
        this.A05 = str;
        this.A04 = bool2;
        this.A06 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PaymentsLoggingSessionData A00() {
        if (this.A06.contains("paymentsLoggingSessionData")) {
            return this.A00;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = NDK.A00(PaymentsFlowName.CHECKOUT);
                }
            }
        }
        return A08;
    }

    public PaymentItemType A01() {
        if (this.A06.contains("paymentItemType")) {
            return this.A01;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = PaymentItemType.A0W;
                }
            }
        }
        return A09;
    }

    public PaymentsWebViewOnlinePaymentParams A02() {
        if (this.A06.contains("paymentsWebViewOnlinePaymentParams")) {
            return this.A02;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = new PaymentsWebViewOnlinePaymentParams(null, "", "", "", "", false);
                }
            }
        }
        return A0A;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PaymentsWebViewParams) {
                PaymentsWebViewParams paymentsWebViewParams = (PaymentsWebViewParams) obj;
                if (this.A07 != paymentsWebViewParams.A07 || A01() != paymentsWebViewParams.A01() || !C24750yX.areEqual(A00(), paymentsWebViewParams.A00()) || !C24750yX.areEqual(A02(), paymentsWebViewParams.A02()) || !C24750yX.areEqual(this.A03, paymentsWebViewParams.A03) || !C24750yX.areEqual(this.A05, paymentsWebViewParams.A05) || !C24750yX.areEqual(this.A04, paymentsWebViewParams.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A05, C2N6.A04(this.A03, C2N6.A04(A02(), C2N6.A04(A00(), (C2N6.A05(this.A07) * 31) + AbstractC165647oU.A08(A01()))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A07 ? 1 : 0);
        C18P.A0x(parcel, this.A01);
        C18P.A0w(parcel, this.A00, i);
        C18P.A0w(parcel, this.A02, i);
        AbstractC44814L6t.A15(parcel, this.A03);
        parcel.writeString(this.A05);
        AbstractC44814L6t.A15(parcel, this.A04);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
