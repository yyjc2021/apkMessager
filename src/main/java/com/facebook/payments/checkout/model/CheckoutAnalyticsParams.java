package com.facebook.payments.checkout.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECJ;
import p000X.L8J;

/* loaded from: classes9.dex */
public final class CheckoutAnalyticsParams implements Parcelable {
    public static volatile PaymentsFlowStep A04;
    public static volatile PaymentsFlowStep A05;
    public static final Parcelable.Creator CREATOR = L8J.A00(83);
    public PaymentsFlowStep A00;
    public PaymentsFlowStep A01;
    public PaymentsLoggingSessionData A02;
    public Set A03;

    private PaymentsFlowStep A00() {
        if (this.A03.contains("checkoutScreenFlowStep")) {
            return this.A00;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = PaymentsFlowStep.A0I;
                }
            }
        }
        return A04;
    }

    private PaymentsFlowStep A01() {
        if (this.A03.contains("ctaButtonPaymentsFlowStep")) {
            return this.A01;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = PaymentsFlowStep.A1W;
                }
            }
        }
        return A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CheckoutAnalyticsParams) {
                CheckoutAnalyticsParams checkoutAnalyticsParams = (CheckoutAnalyticsParams) obj;
                if (A00() != checkoutAnalyticsParams.A00() || A01() != checkoutAnalyticsParams.A01() || !C24750yX.areEqual(this.A02, checkoutAnalyticsParams.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, ((AbstractC165647oU.A08(A00()) + 31) * 31) + ECJ.A01(A01()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A00);
        C18P.A0x(parcel, this.A01);
        parcel.writeParcelable(this.A02, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
