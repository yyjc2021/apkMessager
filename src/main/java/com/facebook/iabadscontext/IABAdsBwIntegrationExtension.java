package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC36440HSv;
import p000X.AbstractC36441HSw;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C54144QqG;
import p000X.PxK;
import p000X.PxL;

/* loaded from: classes9.dex */
public final class IABAdsBwIntegrationExtension extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C54144QqG(7);
    public Integer A00;
    public Integer A01;
    public Integer A02;
    public Long A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public Map A0A;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IABAdsBwIntegrationExtension) {
                IABAdsBwIntegrationExtension iABAdsBwIntegrationExtension = (IABAdsBwIntegrationExtension) obj;
                if (this.A01 != iABAdsBwIntegrationExtension.A01 || this.A02 != iABAdsBwIntegrationExtension.A02 || !C24750yX.areEqual(this.A08, iABAdsBwIntegrationExtension.A08) || !C24750yX.areEqual(this.A03, iABAdsBwIntegrationExtension.A03) || !C24750yX.areEqual(this.A05, iABAdsBwIntegrationExtension.A05) || !C24750yX.areEqual(this.A04, iABAdsBwIntegrationExtension.A04) || !C24750yX.areEqual(this.A00, iABAdsBwIntegrationExtension.A00) || !C24750yX.areEqual(this.A06, iABAdsBwIntegrationExtension.A06) || !C24750yX.areEqual(this.A09, iABAdsBwIntegrationExtension.A09) || !C24750yX.areEqual(this.A07, iABAdsBwIntegrationExtension.A07) || !C24750yX.areEqual(this.A0A, iABAdsBwIntegrationExtension.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A01;
        int iA03 = C18Q.A03(num, PxK.A00(num)) * 31;
        Integer num2 = this.A02;
        return C18N.A07(this.A0A, (((((((((((((((AbstractC36440HSv.A0A(num2, PxL.A00(num2), iA03) + C18P.A05(this.A08)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A09)) * 31) + AbstractC93734aB.A04(this.A07)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IABAdsBwIntegrationExtension(bwIType=");
        Integer num = this.A01;
        sbA0k.append(num != null ? PxK.A00(num) : StrictModeDI.empty);
        sbA0k.append(", partnerType=");
        Integer num2 = this.A02;
        sbA0k.append(num2 != null ? PxL.A00(num2) : StrictModeDI.empty);
        sbA0k.append(", loadingPageUrl=");
        sbA0k.append(this.A08);
        sbA0k.append(", oauthIntegrationId=");
        sbA0k.append(this.A03);
        sbA0k.append(", apiKey=");
        sbA0k.append(this.A05);
        sbA0k.append(", accessToken=");
        sbA0k.append(this.A04);
        sbA0k.append(", accessTokenExpiryDateInSecs=");
        sbA0k.append(this.A00);
        sbA0k.append(", bauProductUrl=");
        sbA0k.append(this.A06);
        sbA0k.append(", pageName=");
        sbA0k.append(this.A09);
        sbA0k.append(", externalId=");
        sbA0k.append(this.A07);
        sbA0k.append(", productIdsMap=");
        return AnonymousClass001.A0a(this.A0A, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(PxK.A00(this.A01));
        parcel.writeString(PxL.A00(this.A02));
        parcel.writeString(this.A08);
        C18P.A0z(parcel, this.A03);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        C18P.A0y(parcel, this.A00);
        parcel.writeString(this.A06);
        parcel.writeString(this.A09);
        parcel.writeString(this.A07);
        Map map = this.A0A;
        parcel.writeInt(map.size());
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            parcel.writeString((String) AbstractC36441HSw.A0D(parcel, itA12));
        }
    }
}
