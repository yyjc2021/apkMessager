package p000X;

import android.net.Uri;

/* loaded from: classes6.dex */
public final class BRS extends C0JW {
    public final int A00;
    public final long A01;
    public final Uri A02;
    public final EnumC25989CMj A03;
    public final Integer A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final boolean A0E;

    public BRS(Uri uri, EnumC25989CMj enumC25989CMj, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, long j, boolean z) {
        this.A01 = j;
        this.A0A = str;
        this.A02 = uri;
        this.A09 = str2;
        this.A0B = str3;
        this.A06 = str4;
        this.A00 = i;
        this.A07 = str5;
        this.A04 = num;
        this.A0E = z;
        this.A05 = str6;
        this.A0D = str7;
        this.A0C = str8;
        this.A08 = str9;
        this.A03 = enumC25989CMj;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRS) {
                BRS brs = (BRS) obj;
                if (this.A01 != brs.A01 || !C24750yX.areEqual(this.A0A, brs.A0A) || !C24750yX.areEqual(this.A02, brs.A02) || !C24750yX.areEqual(this.A09, brs.A09) || !C24750yX.areEqual(this.A0B, brs.A0B) || !C24750yX.areEqual(this.A06, brs.A06) || this.A00 != brs.A00 || !C24750yX.areEqual(this.A07, brs.A07) || !C24750yX.areEqual(this.A04, brs.A04) || this.A0E != brs.A0E || !C24750yX.areEqual(this.A05, brs.A05) || !C24750yX.areEqual(this.A0D, brs.A0D) || !C24750yX.areEqual(this.A0C, brs.A0C) || !C24750yX.areEqual(this.A08, brs.A08) || this.A03 != brs.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((AbstractC56782gY.A01((((((((((AnonymousClass001.A04(this.A09, (((AbstractC22358AkJ.A03(this.A01) + C18P.A05(this.A0A)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A06)) * 31) + this.A00) * 31) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A04)) * 31, this.A0E) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A0D)) * 31) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A08)) * 31) + AbstractC93734aB.A02(this.A03);
    }
}
