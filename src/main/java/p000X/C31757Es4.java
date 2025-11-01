package p000X;

import java.util.List;

/* renamed from: X.Es4, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31757Es4 extends C0JW {
    public final EnumC32497FMp A00;
    public final C27543Cx4 A01;
    public final C27289Cs3 A02;
    public final EnumC681038m A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final List A0D;
    public final List A0E;
    public final List A0F;
    public final boolean A0G;
    public final boolean A0H;

    public C31757Es4(EnumC32497FMp enumC32497FMp, C27543Cx4 c27543Cx4, C27289Cs3 c27289Cs3, EnumC681038m enumC681038m, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list, List list2, List list3, boolean z, boolean z2) {
        C24750yX.A0G(enumC32497FMp, 1);
        AbstractC22363AkO.A1V(str, str2, list, str3, str4);
        this.A00 = enumC32497FMp;
        this.A04 = str;
        this.A08 = str2;
        this.A0F = list;
        this.A07 = str3;
        this.A06 = str4;
        this.A01 = c27543Cx4;
        this.A02 = c27289Cs3;
        this.A0G = z;
        this.A0A = str5;
        this.A0B = str6;
        this.A09 = str7;
        this.A0E = list2;
        this.A0D = list3;
        this.A05 = str8;
        this.A03 = enumC681038m;
        this.A0C = str9;
        this.A0H = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31757Es4) {
                C31757Es4 c31757Es4 = (C31757Es4) obj;
                if (this.A00 != c31757Es4.A00 || !C24750yX.areEqual(this.A04, c31757Es4.A04) || !C24750yX.areEqual(this.A08, c31757Es4.A08) || !C24750yX.areEqual(this.A0F, c31757Es4.A0F) || !C24750yX.areEqual(this.A07, c31757Es4.A07) || !C24750yX.areEqual(this.A06, c31757Es4.A06) || !C24750yX.areEqual(this.A01, c31757Es4.A01) || !C24750yX.areEqual(this.A02, c31757Es4.A02) || this.A0G != c31757Es4.A0G || !C24750yX.areEqual(this.A0A, c31757Es4.A0A) || !C24750yX.areEqual(this.A0B, c31757Es4.A0B) || !C24750yX.areEqual(this.A09, c31757Es4.A09) || !C24750yX.areEqual(this.A0E, c31757Es4.A0E) || !C24750yX.areEqual(this.A0D, c31757Es4.A0D) || !C24750yX.areEqual(this.A05, c31757Es4.A05) || this.A03 != c31757Es4.A03 || !C24750yX.areEqual(this.A0C, c31757Es4.A0C) || this.A0H != c31757Es4.A0H) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((AbstractC56782gY.A01((((AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A07, AnonymousClass002.A03(this.A0F, AnonymousClass001.A04(this.A08, AnonymousClass001.A04(this.A04, C18N.A06(this.A00)))))) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31, this.A0G) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A0E)) * 31) + AnonymousClass001.A00(this.A0D)) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A04(this.A0C)) * 31) + AbstractC56782gY.A02(this.A0H);
    }
}
