package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BSd extends C0JW {
    public String A06 = null;
    public String A05 = null;
    public String A04 = null;
    public String A03 = null;
    public C03R A09 = null;
    public C03R A0A = null;
    public C03R A07 = null;
    public C03R A08 = null;
    public P1K A01 = null;
    public P1K A02 = null;
    public C03R A0B = null;
    public C03R A0C = null;
    public P1K A00 = null;

    public BSd() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static /* synthetic */ BSd A00(P1K p1k, P1K p1k2, P1K p1k3, BSd bSd, String str, String str2, String str3, String str4, C03R c03r, C03R c03r2, C03R c03r3, C03R c03r4, C03R c03r5, C03R c03r6, int i) {
        if ((i & 1) != 0) {
            str = bSd.A06;
        }
        if ((i & 2) != 0) {
            str2 = bSd.A05;
        }
        if ((i & 4) != 0) {
            str3 = bSd.A04;
        }
        if ((i & 8) != 0) {
            str4 = bSd.A03;
        }
        if ((i & 16) != 0) {
            c03r = bSd.A09;
        }
        if ((i & 32) != 0) {
            c03r2 = bSd.A0A;
        }
        if ((i & 64) != 0) {
            c03r3 = bSd.A07;
        }
        if ((i & 128) != 0) {
            c03r4 = bSd.A08;
        }
        if ((i & 256) != 0) {
            p1k = bSd.A01;
        }
        if ((i & 512) != 0) {
            p1k2 = bSd.A02;
        }
        if ((i & 1024) != 0) {
            c03r5 = bSd.A0B;
        }
        if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            c03r6 = bSd.A0C;
        }
        if ((i & 4096) != 0) {
            p1k3 = bSd.A00;
        }
        BSd bSd2 = new BSd();
        bSd2.A06 = str;
        bSd2.A05 = str2;
        bSd2.A04 = str3;
        bSd2.A03 = str4;
        bSd2.A09 = c03r;
        bSd2.A0A = c03r2;
        bSd2.A07 = c03r3;
        bSd2.A08 = c03r4;
        bSd2.A01 = p1k;
        bSd2.A02 = p1k2;
        bSd2.A0B = c03r5;
        bSd2.A0C = c03r6;
        bSd2.A00 = p1k3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bSd2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BSd) {
                BSd bSd = (BSd) obj;
                if (!C24750yX.areEqual(this.A06, bSd.A06) || !C24750yX.areEqual(this.A05, bSd.A05) || !C24750yX.areEqual(this.A04, bSd.A04) || !C24750yX.areEqual(this.A03, bSd.A03) || !C24750yX.areEqual(this.A09, bSd.A09) || !C24750yX.areEqual(this.A0A, bSd.A0A) || !C24750yX.areEqual(this.A07, bSd.A07) || !C24750yX.areEqual(this.A08, bSd.A08) || !C24750yX.areEqual(this.A01, bSd.A01) || !C24750yX.areEqual(this.A02, bSd.A02) || !C24750yX.areEqual(this.A0B, bSd.A0B) || !C24750yX.areEqual(this.A0C, bSd.A0C) || !C24750yX.areEqual(this.A00, bSd.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((((C18P.A05(this.A06) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A03)) * 31) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A0A)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + AnonymousClass001.A00(this.A0C)) * 31) + AbstractC93734aB.A02(this.A00);
    }
}
