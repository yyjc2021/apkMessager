package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC56782gY;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C54144QqG;

/* loaded from: classes10.dex */
public final class IABBookmarkDataExtension extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(13);
    public Integer A00;
    public Integer A01;
    public Integer A02;
    public Integer A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "CENTER";
            case 2:
                return "END";
            case 3:
                return "UNRECOGNIZED";
            default:
                return "START";
        }
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "TEXT";
            case 2:
                return "CSS_SELECTOR";
            case 3:
                return "XPATH";
            case 4:
                return "UNRECOGNIZED";
            default:
                return "ELEMENT_ID";
        }
    }

    public static String A02(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "AUTO_SCROLL";
            case 2:
                return "FOOTER_TAP_SCROLL";
            default:
                return "UNRECOGNIZED";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IABBookmarkDataExtension) {
                IABBookmarkDataExtension iABBookmarkDataExtension = (IABBookmarkDataExtension) obj;
                if (this.A00 != iABBookmarkDataExtension.A00 || !C24750yX.areEqual(this.A06, iABBookmarkDataExtension.A06) || this.A07 != iABBookmarkDataExtension.A07 || !C24750yX.areEqual(this.A02, iABBookmarkDataExtension.A02) || this.A03 != iABBookmarkDataExtension.A03 || !C24750yX.areEqual(this.A04, iABBookmarkDataExtension.A04) || !C24750yX.areEqual(this.A05, iABBookmarkDataExtension.A05) || this.A01 != iABBookmarkDataExtension.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A00;
        int iA01 = (AbstractC56782gY.A01(AnonymousClass001.A04(this.A06, C18Q.A03(num, A01(num)) * 31), this.A07) + AnonymousClass001.A00(this.A02)) * 31;
        Integer num2 = this.A03;
        int iA03 = (((((iA01 + (num2 == null ? 0 : C18Q.A03(num2, A00(num2)))) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A05)) * 31;
        Integer num3 = this.A01;
        return iA03 + (num3 != null ? C18Q.A03(num3, A02(num3)) : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IABBookmarkDataExtension(elementSelectorType=");
        Integer num = this.A00;
        sbA0k.append(num != null ? A01(num) : StrictModeDI.empty);
        sbA0k.append(", elementSelectorString=");
        sbA0k.append(this.A06);
        sbA0k.append(", highlightElement=");
        sbA0k.append(this.A07);
        sbA0k.append(", viewportLandingOffsetPx=");
        sbA0k.append(this.A02);
        sbA0k.append(", viewportLandingZone=");
        Integer num2 = this.A03;
        sbA0k.append(num2 != null ? A00(num2) : StrictModeDI.empty);
        sbA0k.append(", bookmarkId=");
        sbA0k.append(this.A04);
        sbA0k.append(", bookmarkSource=");
        sbA0k.append(this.A05);
        sbA0k.append(", scrollBehaviorType=");
        Integer num3 = this.A01;
        return AbstractC22360AkL.A0t(num3 != null ? A02(num3) : StrictModeDI.empty, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(A01(this.A00));
        parcel.writeString(this.A06);
        parcel.writeInt(this.A07 ? 1 : 0);
        C18P.A0y(parcel, this.A02);
        Integer num = this.A03;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(A00(num));
        }
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        Integer num2 = this.A01;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(A02(num2));
        }
    }
}
