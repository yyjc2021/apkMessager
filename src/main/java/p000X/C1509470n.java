package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.70n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1509470n implements InterfaceC21900AcK {
    public final C7JN A00;
    public final boolean A01;

    public C1509470n() {
        this.A01 = false;
        this.A00 = null;
    }

    @NeverInline
    public C1509470n(C80P c80p) {
        this.A01 = c80p.A01;
        this.A00 = c80p.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1509470n) {
                C1509470n c1509470n = (C1509470n) obj;
                if (this.A01 != c1509470n.A01 || !C24750yX.areEqual(this.A00, c1509470n.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A05(this.A01));
    }
}
