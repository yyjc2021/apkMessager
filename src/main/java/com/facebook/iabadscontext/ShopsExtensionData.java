package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.List;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C54144QqG;

/* loaded from: classes9.dex */
public final class ShopsExtensionData extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54144QqG(26);
    public ResultReceiver A00;
    public Integer A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public List A0C;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ShopsExtensionData) {
                ShopsExtensionData shopsExtensionData = (ShopsExtensionData) obj;
                if (!C24750yX.areEqual(this.A06, shopsExtensionData.A06) || !C24750yX.areEqual(this.A08, shopsExtensionData.A08) || !C24750yX.areEqual(this.A07, shopsExtensionData.A07) || !C24750yX.areEqual(this.A05, shopsExtensionData.A05) || !C24750yX.areEqual(this.A03, shopsExtensionData.A03) || !C24750yX.areEqual(this.A0C, shopsExtensionData.A0C) || !C24750yX.areEqual(this.A0B, shopsExtensionData.A0B) || !C24750yX.areEqual(this.A04, shopsExtensionData.A04) || !C24750yX.areEqual(this.A01, shopsExtensionData.A01) || !C24750yX.areEqual(this.A09, shopsExtensionData.A09) || !C24750yX.areEqual(this.A02, shopsExtensionData.A02) || !C24750yX.areEqual(this.A0A, shopsExtensionData.A0A) || !C24750yX.areEqual(this.A00, shopsExtensionData.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((((C18P.A05(this.A06) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A03)) * 31) + AnonymousClass001.A00(this.A0C)) * 31) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A0A)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ShopsExtensionData(referralExperience=");
        sbA0k.append(this.A06);
        sbA0k.append(", referralPage=");
        sbA0k.append(this.A08);
        sbA0k.append(", referralModule=");
        sbA0k.append(this.A07);
        sbA0k.append(", referralComponent=");
        sbA0k.append(this.A05);
        sbA0k.append(", merchantId=");
        sbA0k.append(this.A03);
        sbA0k.append(", productIds=");
        sbA0k.append(this.A0C);
        sbA0k.append(", surfaceSession=");
        sbA0k.append(this.A0B);
        sbA0k.append(", overrideExternalBrowserURL=");
        sbA0k.append(this.A04);
        sbA0k.append(", subtotalWithPromosAppliedAmount=");
        sbA0k.append(this.A01);
        sbA0k.append(", subtotalWithPromosAppliedCurrency=");
        sbA0k.append(this.A09);
        sbA0k.append(", subtotalWithoutPromosAppliedAmount=");
        sbA0k.append(this.A02);
        sbA0k.append(", subtotalWithoutPromosAppliedCurrency=");
        sbA0k.append(this.A0A);
        sbA0k.append(", onDismissResultReceiver=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A06);
        parcel.writeString(this.A08);
        parcel.writeString(this.A07);
        parcel.writeString(this.A05);
        parcel.writeString(this.A03);
        parcel.writeStringList(this.A0C);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A04);
        C18P.A0y(parcel, this.A01);
        parcel.writeString(this.A09);
        C18P.A0y(parcel, this.A02);
        parcel.writeString(this.A0A);
        parcel.writeParcelable(this.A00, i);
    }
}
