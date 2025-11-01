package com.facebook.payments.confirmation;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.L8J;
import p000X.Lf3;
import p000X.NQ3;

/* loaded from: classes8.dex */
public final class SubscriptionConfirmationViewParam implements Parcelable {
    public static final Parcelable.Creator CREATOR = new L8J(95);
    public Lf3 A00;
    public Lf3 A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SubscriptionConfirmationViewParam) {
                SubscriptionConfirmationViewParam subscriptionConfirmationViewParam = (SubscriptionConfirmationViewParam) obj;
                if (!C24750yX.areEqual(this.A02, subscriptionConfirmationViewParam.A02) || !C24750yX.areEqual(this.A03, subscriptionConfirmationViewParam.A03) || !C24750yX.areEqual(this.A00, subscriptionConfirmationViewParam.A00) || !C24750yX.areEqual(this.A01, subscriptionConfirmationViewParam.A01) || !C24750yX.areEqual(this.A04, subscriptionConfirmationViewParam.A04) || !C24750yX.areEqual(this.A05, subscriptionConfirmationViewParam.A05) || !C24750yX.areEqual(this.A06, subscriptionConfirmationViewParam.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A03(this.A02)))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        Lf3 lf3 = this.A00;
        if (lf3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, lf3);
        }
        Lf3 lf32 = this.A01;
        if (lf32 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, lf32);
        }
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        String str = this.A06;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
