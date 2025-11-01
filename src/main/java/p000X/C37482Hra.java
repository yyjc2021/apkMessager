package p000X;

import java.util.List;

/* renamed from: X.Hra, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37482Hra extends C45T {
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
        return ((C38289IEz) this.A01.get(i)).A01 == ((C38289IEz) this.A00.get(i2)).A01;
    }
}
