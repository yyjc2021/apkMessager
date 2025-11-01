package com.facebook.payments.p2p.phases;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.p2p.messenger.common.idv.IdvPhaseLifecycleData;
import p000X.AbstractC44815L6u;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;
import p000X.C58462jc;
import p000X.NQ3;

/* loaded from: classes9.dex */
public final class PaymentPhaseWrapper implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(61);
    public C58462jc A00;
    public IdvPhaseLifecycleData A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PaymentPhaseWrapper) {
                PaymentPhaseWrapper paymentPhaseWrapper = (PaymentPhaseWrapper) obj;
                if (!C24750yX.areEqual(this.A01, paymentPhaseWrapper.A01) || !C24750yX.areEqual(this.A00, paymentPhaseWrapper.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A03(this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC44815L6u.A0w(parcel, this.A01, i);
        NQ3.A09(parcel, this.A00);
    }
}
