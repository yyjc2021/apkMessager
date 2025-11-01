package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C54144QqG;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PaypalData extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54144QqG(24);
    public List A01 = null;
    public String A00 = null;

    public PaypalData() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PaypalData) {
                PaypalData paypalData = (PaypalData) obj;
                if (!C24750yX.areEqual(this.A01, paypalData.A01) || !C24750yX.areEqual(this.A00, paypalData.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A01) * 31) + AbstractC93734aB.A04(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PaypalData(mfaEligibleDomains=");
        sbA0k.append(this.A01);
        sbA0k.append(", mfaAuthType=");
        return AbstractC22360AkL.A0t(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeStringList(this.A01);
        parcel.writeString(this.A00);
    }
}
