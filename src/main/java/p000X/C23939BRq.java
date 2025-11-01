package p000X;

import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.BRq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23939BRq extends C0JW {
    public C22381Akh A00;
    public BSQ A01;
    public String A02;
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
    public List A0D;

    public C23939BRq() {
        C17700kr c17700kr = C17700kr.A00;
        C22381Akh c22381Akh = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
        C24750yX.A0G(c17700kr, 12);
        A00(this);
        this.A01 = null;
        this.A0D = c17700kr;
        this.A00 = c22381Akh;
        this.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(C23939BRq c23939BRq) {
        c23939BRq.A05 = null;
        c23939BRq.A04 = null;
        c23939BRq.A06 = null;
        c23939BRq.A03 = null;
        c23939BRq.A09 = null;
        c23939BRq.A0A = null;
        c23939BRq.A0C = null;
        c23939BRq.A0B = null;
        c23939BRq.A08 = null;
        c23939BRq.A07 = null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23939BRq) {
                C23939BRq c23939BRq = (C23939BRq) obj;
                if (!C24750yX.areEqual(this.A05, c23939BRq.A05) || !C24750yX.areEqual(this.A04, c23939BRq.A04) || !C24750yX.areEqual(this.A06, c23939BRq.A06) || !C24750yX.areEqual(this.A03, c23939BRq.A03) || !C24750yX.areEqual(this.A09, c23939BRq.A09) || !C24750yX.areEqual(this.A0A, c23939BRq.A0A) || !C24750yX.areEqual(this.A0C, c23939BRq.A0C) || !C24750yX.areEqual(this.A0B, c23939BRq.A0B) || !C24750yX.areEqual(this.A08, c23939BRq.A08) || !C24750yX.areEqual(this.A07, c23939BRq.A07) || !C24750yX.areEqual(this.A01, c23939BRq.A01) || !C24750yX.areEqual(this.A0D, c23939BRq.A0D) || !C24750yX.areEqual(this.A00, c23939BRq.A00) || !C24750yX.areEqual(this.A02, c23939BRq.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A0D, ((((((((((((((((((((C18P.A05(this.A05) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A01)) * 31)) + AbstractC93734aB.A04(this.A02)) * 31) + AbstractC56782gY.A00();
    }
}
