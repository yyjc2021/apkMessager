package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C54144QqG;

/* loaded from: classes10.dex */
public final class IgPromoAdsPromoCode extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(20);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IgPromoAdsPromoCode) {
                IgPromoAdsPromoCode igPromoAdsPromoCode = (IgPromoAdsPromoCode) obj;
                if (!C24750yX.areEqual(this.A01, igPromoAdsPromoCode.A01) || !C24750yX.areEqual(this.A00, igPromoAdsPromoCode.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01) + C18P.A05(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0y("IgPromoAdsPromoCode(promoCodeAutofillText=", this.A01, ", offerId=", this.A00, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
    }
}
