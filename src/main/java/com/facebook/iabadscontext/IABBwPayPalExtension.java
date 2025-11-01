package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C54144QqG;

/* loaded from: classes9.dex */
public final class IABBwPayPalExtension extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54144QqG(14);
    public PaypalData A00;
    public String A01;
    public String A02;
    public List A03;
    public boolean A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IABBwPayPalExtension) {
                IABBwPayPalExtension iABBwPayPalExtension = (IABBwPayPalExtension) obj;
                if (this.A04 != iABBwPayPalExtension.A04 || this.A05 != iABBwPayPalExtension.A05 || !C24750yX.areEqual(this.A02, iABBwPayPalExtension.A02) || !C24750yX.areEqual(this.A01, iABBwPayPalExtension.A01) || !C24750yX.areEqual(this.A03, iABBwPayPalExtension.A03) || !C24750yX.areEqual(this.A00, iABBwPayPalExtension.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass001.A04(this.A02, AbstractC56782gY.A01(AbstractC93734aB.A06(this.A04), this.A05)) + C18P.A05(this.A01)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IABBwPayPalExtension(acceleratePayPalLogin=");
        sbA0k.append(this.A04);
        sbA0k.append(", enableCta=");
        sbA0k.append(this.A05);
        sbA0k.append(", testVariant=");
        sbA0k.append(this.A02);
        sbA0k.append(", signedExternalOfferId=");
        sbA0k.append(this.A01);
        sbA0k.append(", experience=");
        sbA0k.append(this.A03);
        sbA0k.append(", data=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeStringList(this.A03);
        PaypalData paypalData = this.A00;
        if (paypalData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            paypalData.writeToParcel(parcel, i);
        }
    }
}
