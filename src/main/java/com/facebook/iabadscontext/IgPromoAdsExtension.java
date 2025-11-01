package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C54144QqG;

/* loaded from: classes10.dex */
public final class IgPromoAdsExtension extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(19);
    public String A00;
    public String A01;
    public List A02;
    public boolean A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IgPromoAdsExtension) {
                IgPromoAdsExtension igPromoAdsExtension = (IgPromoAdsExtension) obj;
                if (!C24750yX.areEqual(this.A00, igPromoAdsExtension.A00) || !C24750yX.areEqual(this.A02, igPromoAdsExtension.A02) || this.A03 != igPromoAdsExtension.A03 || !C24750yX.areEqual(this.A01, igPromoAdsExtension.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass002.A03(this.A02, C18P.A05(this.A00) * 31), this.A03) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IgPromoAdsExtension(advertiserName=");
        sbA0k.append(this.A00);
        sbA0k.append(", promoCodes=");
        sbA0k.append(this.A02);
        sbA0k.append(", isAutofillEnabled=");
        sbA0k.append(this.A03);
        sbA0k.append(", footerSubtype=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A02);
        while (itA12.hasNext()) {
            ((IgPromoAdsPromoCode) itA12.next()).writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeString(this.A01);
    }
}
