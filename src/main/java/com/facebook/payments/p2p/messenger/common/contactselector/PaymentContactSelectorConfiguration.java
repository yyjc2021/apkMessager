package com.facebook.payments.p2p.messenger.common.contactselector;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class PaymentContactSelectorConfiguration implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(37);
    public String A00;
    public boolean A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PaymentContactSelectorConfiguration) {
                PaymentContactSelectorConfiguration paymentContactSelectorConfiguration = (PaymentContactSelectorConfiguration) obj;
                if (!C24750yX.areEqual(this.A00, paymentContactSelectorConfiguration.A00) || this.A01 != paymentContactSelectorConfiguration.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A03(this.A00), this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
