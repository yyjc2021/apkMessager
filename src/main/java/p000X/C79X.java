package p000X;

import java.util.List;

/* renamed from: X.79X, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C79X extends C0JW {
    public final int A00;
    public final Boolean A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final List A0A;
    public final boolean A0B;

    public C79X(Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, int i, boolean z) {
        C24750yX.A0G(list, 1);
        this.A0A = list;
        this.A07 = str;
        this.A08 = str2;
        this.A09 = str3;
        this.A00 = i;
        this.A06 = str4;
        this.A03 = str5;
        this.A04 = str6;
        this.A05 = str7;
        this.A0B = z;
        this.A01 = bool;
        this.A02 = str8;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C79X) {
                C79X c79x = (C79X) obj;
                if (!C24750yX.areEqual(this.A0A, c79x.A0A) || !C24750yX.areEqual(this.A07, c79x.A07) || !C24750yX.areEqual(this.A08, c79x.A08) || !C24750yX.areEqual(this.A09, c79x.A09) || this.A00 != c79x.A00 || !C24750yX.areEqual(this.A06, c79x.A06) || !C24750yX.areEqual(this.A03, c79x.A03) || !C24750yX.areEqual(this.A04, c79x.A04) || !C24750yX.areEqual(this.A05, c79x.A05) || this.A0B != c79x.A0B || !C24750yX.areEqual(this.A01, c79x.A01) || !C24750yX.areEqual(this.A02, c79x.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01((((((((((((((((C18N.A06(this.A0A) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A09)) * 31) + this.A00) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A05)) * 31, this.A0B) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A04(this.A02);
    }
}
