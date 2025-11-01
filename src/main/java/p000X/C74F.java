package p000X;

import java.util.List;

/* renamed from: X.74F, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C74F extends C0JW {
    public final int A00;
    public final Boolean A01;
    public final Boolean A02;
    public final Boolean A03;
    public final Boolean A04;
    public final Boolean A05;
    public final Boolean A06;
    public final Boolean A07;
    public final Boolean A08;
    public final Integer A09;
    public final Long A0A;
    public final Long A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final List A0G;

    public C74F(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Integer num, Long l, Long l2, String str, String str2, String str3, String str4, List list, int i) {
        this.A02 = bool;
        this.A0D = str;
        this.A0C = str2;
        this.A0E = str3;
        this.A0F = str4;
        this.A03 = bool2;
        this.A05 = bool3;
        this.A04 = bool4;
        this.A00 = i;
        this.A0A = l;
        this.A0B = l2;
        this.A07 = bool5;
        this.A06 = bool6;
        this.A08 = bool7;
        this.A01 = bool8;
        this.A09 = num;
        this.A0G = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C74F) {
                C74F c74f = (C74F) obj;
                if (!C24750yX.areEqual(this.A02, c74f.A02) || !C24750yX.areEqual(this.A0D, c74f.A0D) || !C24750yX.areEqual(this.A0C, c74f.A0C) || !C24750yX.areEqual(this.A0E, c74f.A0E) || !C24750yX.areEqual(this.A0F, c74f.A0F) || !C24750yX.areEqual(this.A03, c74f.A03) || !C24750yX.areEqual(this.A05, c74f.A05) || !C24750yX.areEqual(this.A04, c74f.A04) || this.A00 != c74f.A00 || !C24750yX.areEqual(this.A0A, c74f.A0A) || !C24750yX.areEqual(this.A0B, c74f.A0B) || !C24750yX.areEqual(this.A07, c74f.A07) || !C24750yX.areEqual(this.A06, c74f.A06) || !C24750yX.areEqual(this.A08, c74f.A08) || !C24750yX.areEqual(this.A01, c74f.A01) || !C24750yX.areEqual(this.A09, c74f.A09) || !C24750yX.areEqual(this.A0G, c74f.A0G)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A0G, ((((((((((((((((((((((((((((((AnonymousClass001.A00(this.A02) * 31) + C18P.A05(this.A0D)) * 31) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0E)) * 31) + C18P.A05(this.A0F)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + this.A00) * 31) + AnonymousClass001.A00(this.A0A)) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A09)) * 31);
    }

    public C74F() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, C17700kr.A00, 0);
    }
}
