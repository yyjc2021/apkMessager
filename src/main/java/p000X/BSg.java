package p000X;

import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BSg extends C0JW {
    public BSk A00;
    public C22381Akh A01;
    public BSQ A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public List A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;

    public BSg() {
        C22381Akh c22381Akh = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
        C17700kr c17700kr = C17700kr.A00;
        BSk bSk = new BSk(null, 7, 0, false, false, false);
        C24750yX.A0G(c17700kr, 14);
        A00(c22381Akh, this);
        this.A02 = null;
        this.A0H = c17700kr;
        this.A06 = null;
        A01(this);
        this.A0N = false;
        this.A00 = bSk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(C22381Akh c22381Akh, BSg bSg) {
        bSg.A04 = null;
        bSg.A0B = null;
        bSg.A0C = null;
        bSg.A0A = null;
        bSg.A09 = null;
        bSg.A05 = null;
        bSg.A0G = null;
        bSg.A0E = null;
        bSg.A0F = null;
        bSg.A03 = null;
        bSg.A07 = null;
        bSg.A01 = c22381Akh;
    }

    public static void A01(BSg bSg) {
        bSg.A0D = null;
        bSg.A08 = null;
        bSg.A0K = false;
        bSg.A0J = false;
        bSg.A0I = false;
        bSg.A0P = false;
        bSg.A0O = false;
        bSg.A0L = false;
        bSg.A0M = false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BSg) {
                BSg bSg = (BSg) obj;
                if (!C24750yX.areEqual(this.A04, bSg.A04) || !C24750yX.areEqual(this.A0B, bSg.A0B) || !C24750yX.areEqual(this.A0C, bSg.A0C) || !C24750yX.areEqual(this.A0A, bSg.A0A) || !C24750yX.areEqual(this.A09, bSg.A09) || !C24750yX.areEqual(this.A05, bSg.A05) || !C24750yX.areEqual(this.A0G, bSg.A0G) || !C24750yX.areEqual(this.A0E, bSg.A0E) || !C24750yX.areEqual(this.A0F, bSg.A0F) || !C24750yX.areEqual(this.A03, bSg.A03) || !C24750yX.areEqual(this.A07, bSg.A07) || !C24750yX.areEqual(this.A01, bSg.A01) || !C24750yX.areEqual(this.A02, bSg.A02) || !C24750yX.areEqual(this.A0H, bSg.A0H) || !C24750yX.areEqual(this.A06, bSg.A06) || !C24750yX.areEqual(this.A0D, bSg.A0D) || !C24750yX.areEqual(this.A08, bSg.A08) || this.A0K != bSg.A0K || this.A0J != bSg.A0J || this.A0I != bSg.A0I || this.A0P != bSg.A0P || this.A0O != bSg.A0O || this.A0L != bSg.A0L || this.A0M != bSg.A0M || this.A0N != bSg.A0N || !C24750yX.areEqual(this.A00, bSg.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((((((AnonymousClass002.A03(this.A0H, (AnonymousClass002.A03(this.A01, ((((((((((((((((((((C18P.A05(this.A04) * 31) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A0G)) * 31) + C18P.A05(this.A0E)) * 31) + C18P.A05(this.A0F)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A06)) * 31) + AbstractC56782gY.A00()) * 31) + C18P.A05(this.A0D)) * 31) + AbstractC93734aB.A04(this.A08)) * 31, this.A0K), this.A0J), this.A0I), this.A0P), this.A0O), this.A0L), this.A0M), this.A0N));
    }
}
