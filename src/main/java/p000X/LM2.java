package p000X;

import java.util.List;

/* loaded from: classes9.dex */
public final class LM2 extends C45T {
    public List A00;
    public List A01;

    @Override // p000X.C45T
    public int A02() {
        return this.A00.size();
    }

    @Override // p000X.C45T
    public int A03() {
        return this.A01.size();
    }

    @Override // p000X.C45T
    public boolean A04(int i, int i2) {
        return C24750yX.areEqual(this.A01.get(i), this.A00.get(i2));
    }

    @Override // p000X.C45T
    public boolean A05(int i, int i2) {
        ORT ort = (ORT) this.A01.get(i);
        ORT ort2 = (ORT) this.A00.get(i2);
        if ((ort instanceof Lr8) && (ort2 instanceof Lr8)) {
            Lr8 lr8 = (Lr8) ort;
            Lr8 lr82 = (Lr8) ort2;
            return C24750yX.areEqual(lr8.A06, lr82.A06) && C24750yX.areEqual(lr8.A05, lr82.A05);
        }
        if ((ort instanceof Lr7) && (ort2 instanceof Lr7)) {
            return C24750yX.areEqual(((Lr7) ort).A01, ((Lr7) ort2).A01);
        }
        return false;
    }
}
