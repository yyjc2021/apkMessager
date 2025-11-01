package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.AqW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22726AqW extends C0JW {
    public final C45441zC A00;
    public final C45441zC A01;
    public final C45441zC A02;
    public final C45441zC A03;
    public final C45441zC A04;
    public final C45441zC A05;
    public final Function0 A06;
    public final boolean A07;
    public final boolean A08;

    public C22726AqW(C45441zC c45441zC, C45441zC c45441zC2, C45441zC c45441zC3, C45441zC c45441zC4, C45441zC c45441zC5, C45441zC c45441zC6, Function0 function0, boolean z, boolean z2) {
        C24750yX.A0G(c45441zC, 1);
        AbstractC22363AkO.A1V(c45441zC2, c45441zC3, c45441zC4, c45441zC5, c45441zC6);
        C24750yX.A0G(function0, 9);
        this.A04 = c45441zC;
        this.A05 = c45441zC2;
        this.A01 = c45441zC3;
        this.A00 = c45441zC4;
        this.A02 = c45441zC5;
        this.A03 = c45441zC6;
        this.A07 = z;
        this.A08 = z2;
        this.A06 = function0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C22726AqW) {
                C22726AqW c22726AqW = (C22726AqW) obj;
                if (!C24750yX.areEqual(this.A04, c22726AqW.A04) || !C24750yX.areEqual(this.A05, c22726AqW.A05) || !C24750yX.areEqual(this.A01, c22726AqW.A01) || !C24750yX.areEqual(this.A00, c22726AqW.A00) || !C24750yX.areEqual(this.A02, c22726AqW.A02) || !C24750yX.areEqual(this.A03, c22726AqW.A03) || this.A07 != c22726AqW.A07 || this.A08 != c22726AqW.A08 || !C24750yX.areEqual(this.A06, c22726AqW.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A06, AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A05, C18N.A06(this.A04)))))), this.A07), this.A08));
    }
}
