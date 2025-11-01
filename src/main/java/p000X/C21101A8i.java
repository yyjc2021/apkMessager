package p000X;

import android.graphics.Rect;

/* renamed from: X.A8i */
/* loaded from: classes5.dex */
public final class C21101A8i implements InterfaceC22292AjF {
    public final C40811qQ A00;
    public final C208849wC A01;
    public final C208859wD A02;

    public C21101A8i(C40811qQ c40811qQ, C208849wC c208849wC, C208859wD c208859wD) {
        C24750yX.A0J(c208859wD, c208849wC);
        this.A00 = c40811qQ;
        this.A02 = c208859wD;
        this.A01 = c208849wC;
        int i = c40811qQ.A02;
        int i2 = c40811qQ.A01;
        if (i - i2 == 0 && c40811qQ.A00 - c40811qQ.A03 == 0) {
            throw AnonymousClass001.A0L("Bounds must be non zero");
        }
        if (i2 != 0 && c40811qQ.A03 != 0) {
            throw AnonymousClass001.A0L("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    @Override // p000X.InterfaceC21923Ach
    public Rect AcO() {
        C40811qQ c40811qQ = this.A00;
        return new Rect(c40811qQ.A01, c40811qQ.A03, c40811qQ.A02, c40811qQ.A00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
                C21101A8i c21101A8i = (C21101A8i) obj;
                if (!C24750yX.areEqual(this.A00, c21101A8i.A00) || !C24750yX.areEqual(this.A02, c21101A8i.A02) || !C24750yX.areEqual(this.A01, c21101A8i.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A02, C18N.A06(this.A00)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HardwareFoldingFeature");
        sbA0k.append(" { ");
        sbA0k.append(this.A00);
        sbA0k.append(C18M.A00(262));
        sbA0k.append(this.A02);
        sbA0k.append(", state=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0e(" }", sbA0k);
    }
}
