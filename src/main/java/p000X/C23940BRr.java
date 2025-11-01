package p000X;

import android.net.Uri;

/* renamed from: X.BRr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23940BRr extends C0JW {
    public final long A00;
    public final Uri A01;
    public final EnumC25989CMj A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final Integer A0F;

    public C23940BRr(Uri uri, EnumC25989CMj enumC25989CMj, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, boolean z, boolean z2) {
        C24750yX.A0G(str2, 4);
        this.A00 = j;
        this.A09 = str;
        this.A01 = uri;
        this.A07 = str2;
        this.A0A = str3;
        this.A05 = str4;
        this.A03 = num;
        this.A06 = str5;
        this.A0F = num2;
        this.A0D = z;
        this.A0E = z2;
        this.A04 = str6;
        this.A0C = str7;
        this.A0B = str8;
        this.A08 = str9;
        this.A02 = enumC25989CMj;
    }

    public static Long A00(Object obj) {
        C23940BRr c23940BRr = (C23940BRr) obj;
        C24750yX.A0G(c23940BRr, 0);
        return Long.valueOf(c23940BRr.A00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23940BRr) {
                C23940BRr c23940BRr = (C23940BRr) obj;
                if (this.A00 != c23940BRr.A00 || !C24750yX.areEqual(this.A09, c23940BRr.A09) || !C24750yX.areEqual(this.A01, c23940BRr.A01) || !C24750yX.areEqual(this.A07, c23940BRr.A07) || !C24750yX.areEqual(this.A0A, c23940BRr.A0A) || !C24750yX.areEqual(this.A05, c23940BRr.A05) || !C24750yX.areEqual(this.A03, c23940BRr.A03) || !C24750yX.areEqual(this.A06, c23940BRr.A06) || !C24750yX.areEqual(this.A0F, c23940BRr.A0F) || this.A0D != c23940BRr.A0D || this.A0E != c23940BRr.A0E || !C24750yX.areEqual(this.A04, c23940BRr.A04) || !C24750yX.areEqual(this.A0C, c23940BRr.A0C) || !C24750yX.areEqual(this.A0B, c23940BRr.A0B) || !C24750yX.areEqual(this.A08, c23940BRr.A08) || this.A02 != c23940BRr.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((AbstractC56782gY.A01(AbstractC56782gY.A01((((((((((AnonymousClass001.A04(this.A07, (((AbstractC22358AkJ.A03(this.A00) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A0F)) * 31, this.A0D), this.A0E) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A08)) * 31) + AbstractC93734aB.A02(this.A02);
    }
}
