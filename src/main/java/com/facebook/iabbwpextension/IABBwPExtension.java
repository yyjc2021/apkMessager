package com.facebook.iabbwpextension;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C54144QqG;
import p000X.PxM;

/* loaded from: classes9.dex */
public final class IABBwPExtension extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54144QqG(28);
    public int A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IABBwPExtension) {
                IABBwPExtension iABBwPExtension = (IABBwPExtension) obj;
                if (this.A01 != iABBwPExtension.A01 || !C24750yX.areEqual(this.A05, iABBwPExtension.A05) || !C24750yX.areEqual(this.A03, iABBwPExtension.A03) || !C24750yX.areEqual(this.A02, iABBwPExtension.A02) || this.A00 != iABBwPExtension.A00 || !C24750yX.areEqual(this.A04, iABBwPExtension.A04) || !C24750yX.areEqual(this.A06, iABBwPExtension.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A01;
        return (((((((((((C18Q.A03(num, PxM.A00(num)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A02)) * 31) + this.A00) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IABBwPExtension(bwPType=");
        Integer num = this.A01;
        sbA0k.append(num != null ? PxM.A00(num) : StrictModeDI.empty);
        sbA0k.append(", loadingPageUrl=");
        sbA0k.append(this.A05);
        sbA0k.append(", apiKey=");
        sbA0k.append(this.A03);
        sbA0k.append(", accessToken=");
        sbA0k.append(this.A02);
        sbA0k.append(", accessTokenExpiryDateInSecs=");
        sbA0k.append(this.A00);
        sbA0k.append(", bauProductUrl=");
        sbA0k.append(this.A04);
        sbA0k.append(", pageName=");
        return AbstractC22360AkL.A0t(this.A06, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(PxM.A00(this.A01));
        parcel.writeString(this.A05);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A04);
        parcel.writeString(this.A06);
    }
}
