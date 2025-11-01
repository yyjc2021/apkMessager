package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.BRo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23937BRo extends C0JW {
    public final CJV A00;
    public final CharSequence A01;
    public final String A02;
    public final List A03;
    public final List A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    @NeverInline
    public C23937BRo(CJV cjv, CharSequence charSequence, String str, List list, List list2, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(list2, 6);
        this.A08 = z;
        this.A00 = cjv;
        this.A06 = z2;
        this.A07 = z3;
        this.A04 = list;
        this.A03 = list2;
        this.A01 = charSequence;
        this.A02 = str;
        this.A05 = z4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23937BRo) {
                C23937BRo c23937BRo = (C23937BRo) obj;
                if (this.A08 != c23937BRo.A08 || this.A00 != c23937BRo.A00 || this.A06 != c23937BRo.A06 || this.A07 != c23937BRo.A07 || !C24750yX.areEqual(this.A04, c23937BRo.A04) || !C24750yX.areEqual(this.A03, c23937BRo.A03) || !C24750yX.areEqual(this.A01, c23937BRo.A01) || !C24750yX.areEqual(this.A02, c23937BRo.A02) || this.A05 != c23937BRo.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A04, AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, AbstractC93734aB.A06(this.A08)), this.A06), this.A07))) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A04(this.A02)) * 31, this.A05);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C23937BRo() {
        CJV cjv = CJV.A02;
        C17700kr c17700kr = C17700kr.A00;
        this(cjv, null, null, c17700kr, c17700kr, false, false, false, false);
    }
}
