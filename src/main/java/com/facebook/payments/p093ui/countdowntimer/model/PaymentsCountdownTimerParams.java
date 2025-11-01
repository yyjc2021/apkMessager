package com.facebook.payments.p093ui.countdowntimer.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.ECK;

/* loaded from: classes9.dex */
public final class PaymentsCountdownTimerParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(52);
    public long A00;
    public long A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PaymentsCountdownTimerParams) {
                PaymentsCountdownTimerParams paymentsCountdownTimerParams = (PaymentsCountdownTimerParams) obj;
                if (this.A00 != paymentsCountdownTimerParams.A00 || this.A05 != paymentsCountdownTimerParams.A05 || this.A06 != paymentsCountdownTimerParams.A06 || !C24750yX.areEqual(this.A02, paymentsCountdownTimerParams.A02) || this.A01 != paymentsCountdownTimerParams.A01 || !C24750yX.areEqual(this.A03, paymentsCountdownTimerParams.A03) || !C24750yX.areEqual(this.A04, paymentsCountdownTimerParams.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A01(C2N6.A04(this.A02, C2N6.A02(C2N6.A02(C18O.A00(this.A00) + 31, this.A05), this.A06)), this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeString(this.A02);
        parcel.writeLong(this.A01);
        ECK.A1N(parcel, this.A03);
        parcel.writeString(this.A04);
    }
}
