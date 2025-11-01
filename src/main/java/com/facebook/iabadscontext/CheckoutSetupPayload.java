package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C54144QqG;

/* loaded from: classes10.dex */
public final class CheckoutSetupPayload extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(4);
    public Availability A00;
    public PaymentConfig A01;
    public ReceiverInfo A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CheckoutSetupPayload) {
                CheckoutSetupPayload checkoutSetupPayload = (CheckoutSetupPayload) obj;
                if (!C24750yX.areEqual(this.A01, checkoutSetupPayload.A01) || !C24750yX.areEqual(this.A00, checkoutSetupPayload.A00) || !C24750yX.areEqual(this.A02, checkoutSetupPayload.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A00, C18N.A06(this.A01)) + AnonymousClass001.A00(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CheckoutSetupPayload(paymentConfig=");
        sbA0k.append(this.A01);
        sbA0k.append(", availability=");
        sbA0k.append(this.A00);
        sbA0k.append(", receiverInfo=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        this.A01.writeToParcel(parcel, i);
        this.A00.writeToParcel(parcel, i);
        ReceiverInfo receiverInfo = this.A02;
        if (receiverInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            receiverInfo.writeToParcel(parcel, i);
        }
    }
}
