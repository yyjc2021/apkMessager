package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;

/* renamed from: X.710 */
/* loaded from: classes4.dex */
public final class AnonymousClass710 extends C0JW implements InterfaceC21900AcK {
    public final C70z A00;
    public final String A01;
    public final C03R A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;

    public AnonymousClass710(C70z c70z, String str, C03R c03r, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.A04 = z;
        this.A03 = z2;
        this.A09 = z3;
        this.A07 = z4;
        this.A0A = z5;
        this.A06 = z6;
        this.A01 = str;
        this.A02 = c03r;
        this.A05 = z7;
        this.A0B = z8;
        this.A00 = c70z;
        this.A08 = z9;
    }

    public static /* synthetic */ AnonymousClass710 A01(AnonymousClass710 anonymousClass710, String str, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        boolean z8 = z7;
        boolean z9 = z6;
        String str2 = str;
        boolean z10 = z5;
        boolean z11 = z4;
        boolean z12 = z3;
        boolean z13 = z2;
        boolean z14 = z;
        boolean z15 = (i & 1) != 0 ? anonymousClass710.A04 : false;
        if ((i & 2) != 0) {
            z14 = anonymousClass710.A03;
        }
        if ((i & 4) != 0) {
            z13 = anonymousClass710.A09;
        }
        if ((i & 8) != 0) {
            z12 = anonymousClass710.A07;
        }
        if ((i & 16) != 0) {
            z11 = anonymousClass710.A0A;
        }
        if ((i & 32) != 0) {
            z10 = anonymousClass710.A06;
        }
        if ((i & 64) != 0) {
            str2 = anonymousClass710.A01;
        }
        C03R c03r = anonymousClass710.A02;
        if ((i & 256) != 0) {
            z9 = anonymousClass710.A05;
        }
        boolean z16 = anonymousClass710.A0B;
        C70z c70z = anonymousClass710.A00;
        if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            z8 = anonymousClass710.A08;
        }
        C24750yX.A0G(str2, 6);
        C24750yX.A0G(c70z, 10);
        return new AnonymousClass710(c70z, str2, c03r, z15, z14, z13, z12, z11, z10, z9, z16, z8);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnonymousClass710) {
                AnonymousClass710 anonymousClass710 = (AnonymousClass710) obj;
                if (this.A04 != anonymousClass710.A04 || this.A03 != anonymousClass710.A03 || this.A09 != anonymousClass710.A09 || this.A07 != anonymousClass710.A07 || this.A0A != anonymousClass710.A0A || this.A06 != anonymousClass710.A06 || !C24750yX.areEqual(this.A01, anonymousClass710.A01) || !C24750yX.areEqual(this.A02, anonymousClass710.A02) || this.A05 != anonymousClass710.A05 || this.A0B != anonymousClass710.A0B || this.A00 != anonymousClass710.A00 || this.A08 != anonymousClass710.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A00, AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass001.A04(this.A01, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A04), this.A03), this.A09), this.A07), this.A0A), this.A06)) + AnonymousClass001.A00(this.A02)) * 31, this.A05), this.A0B)), this.A08);
    }

    public AnonymousClass710() {
        this(C70z.A02, "", null, false, false, false, false, false, false, false, false, false);
    }
}
