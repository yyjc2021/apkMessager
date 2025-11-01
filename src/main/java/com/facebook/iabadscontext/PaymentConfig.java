package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C54144QqG;

/* loaded from: classes10.dex */
public final class PaymentConfig extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(23);
    public String A00;
    public List A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PaymentConfig) {
                PaymentConfig paymentConfig = (PaymentConfig) obj;
                if (!C24750yX.areEqual(this.A01, paymentConfig.A01) || !C24750yX.areEqual(this.A00, paymentConfig.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, C18N.A06(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PaymentConfig(supportedContainerTypes=");
        sbA0k.append(this.A01);
        sbA0k.append(", paymentMode=");
        return AbstractC22360AkL.A0t(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeStringList(this.A01);
        parcel.writeString(this.A00);
    }
}
