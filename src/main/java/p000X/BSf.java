package p000X;

import android.graphics.Bitmap;
import com.facebook.user.model.UserKey;

/* loaded from: classes6.dex */
public final class BSf extends C0JW {
    public final Bitmap A00;
    public final UserKey A01;
    public final InterfaceC78183kB A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    public BSf(Bitmap bitmap, UserKey userKey, InterfaceC78183kB interfaceC78183kB, Integer num, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A06 = str;
        this.A05 = str2;
        this.A00 = bitmap;
        this.A01 = userKey;
        this.A07 = str3;
        this.A08 = str4;
        this.A09 = z;
        this.A0A = z2;
        this.A0C = z3;
        this.A04 = str5;
        this.A02 = interfaceC78183kB;
        this.A0B = z4;
        this.A03 = num;
    }

    public static BSf A00(Bitmap bitmap, BSf bSf, String str, String str2) {
        UserKey userKey = bSf.A01;
        String str3 = bSf.A07;
        String str4 = bSf.A08;
        boolean z = bSf.A0A;
        boolean z2 = bSf.A0C;
        String str5 = bSf.A04;
        return new BSf(bitmap, userKey, bSf.A02, bSf.A03, str, str2, str3, str4, str5, false, z, z2, bSf.A0B);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BSf) {
                BSf bSf = (BSf) obj;
                if (!C24750yX.areEqual(this.A06, bSf.A06) || !C24750yX.areEqual(this.A05, bSf.A05) || !C24750yX.areEqual(this.A00, bSf.A00) || !C24750yX.areEqual(this.A01, bSf.A01) || !C24750yX.areEqual(this.A07, bSf.A07) || !C24750yX.areEqual(this.A08, bSf.A08) || this.A09 != bSf.A09 || this.A0A != bSf.A0A || this.A0C != bSf.A0C || !C24750yX.areEqual(this.A04, bSf.A04) || !C24750yX.areEqual(this.A02, bSf.A02) || this.A0B != bSf.A0B || this.A03 != bSf.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = 0;
        int iA01 = AbstractC56782gY.A01((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(((((((((((C18P.A05(this.A06) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A08)) * 31, this.A09), this.A0A), this.A0C) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A02)) * 31, this.A0B);
        Integer num = this.A03;
        if (num != null) {
            int iIntValue = num.intValue();
            iA04 = AbstractC22353AkE.A04(1 != iIntValue ? "USER" : "COMMUNITY", iIntValue);
        }
        return iA01 + iA04;
    }

    public BSf() {
        this(null, null, null, null, null, null, null, null, null, true, true, true, false);
    }
}
