package p000X;

import java.util.List;

/* renamed from: X.Lpy */
/* loaded from: classes9.dex */
public final class C46092Lpy extends C0JW {
    public C48688NKo A00;
    public List A01;
    public List A02;

    public C46092Lpy() {
        Integer num = C0RG.A0Y;
        C48688NKo c48688NKo = new C48688NKo(num, num, num);
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 4);
        this.A00 = c48688NKo;
        this.A02 = c17700kr;
        this.A01 = c17700kr;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46092Lpy) {
                C46092Lpy c46092Lpy = (C46092Lpy) obj;
                if (!C24750yX.areEqual(this.A00, c46092Lpy.A00) || !C24750yX.areEqual(this.A02, c46092Lpy.A02) || !C24750yX.areEqual(this.A01, c46092Lpy.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = C18N.A06(this.A00);
        int iA00 = AbstractC56782gY.A00();
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A02, (((iA06 + iA00) * 31) + iA00) * 31));
    }
}
