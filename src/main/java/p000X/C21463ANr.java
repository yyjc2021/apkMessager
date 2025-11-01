package p000X;

/* renamed from: X.ANr, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21463ANr implements E96 {
    public boolean A00;
    public boolean A01;

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    @Override // p000X.E96
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Agj(C6ER c6er, int i, int i2) {
        boolean z;
        boolean z2;
        C24750yX.A0G(c6er, 0);
        int i3 = 0;
        boolean zA1U = AbstractC93754aD.A1U(this.A00 ? 1 : 0, this.A01 ? 1 : 0);
        C6ER c6er2 = C6ER.A04;
        if (c6er != c6er2) {
            z = c6er == C6ER.A03;
        }
        if (c6er != c6er2) {
            z2 = c6er == C6ER.A02;
        }
        if (i2 == 0) {
            if (!z) {
                i3 = 1;
                if (zA1U) {
                    i3 = 2;
                }
            }
            if (!z2) {
                i3 |= zA1U ? 4 : 8;
            }
        }
        return i2 == i - 1 ? zA1U ? i3 | 1 | 8 : i3 | 2 | 4 : i3;
    }
}
