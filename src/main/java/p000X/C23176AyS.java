package p000X;

import java.util.List;

/* renamed from: X.AyS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23176AyS extends C45T {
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
        return C24750yX.areEqual(((C22795Arn) this.A01.get(i)).A09, ((C22795Arn) this.A00.get(i2)).A09);
    }

    @Override // p000X.C45T
    public boolean A05(int i, int i2) {
        return C24750yX.areEqual(this.A01.get(i), this.A00.get(i2));
    }
}
