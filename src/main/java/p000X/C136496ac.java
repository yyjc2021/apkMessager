package p000X;

/* renamed from: X.6ac */
/* loaded from: classes4.dex */
public final class C136496ac {
    public final /* synthetic */ C136456aY A00;

    public C136496ac(C136456aY c136456aY) {
        this.A00 = c136456aY;
    }

    public final void A00(C1H4 c1h4, String str, boolean z, boolean z2, boolean z3) {
        C136456aY c136456aY = this.A00;
        if (str != null && (!C24750yX.areEqual(c136456aY.A0A, str) || z)) {
            C136526af c136526af = (C136526af) c136456aY.A0V.A00.get();
            C60U c60u = c136456aY.A03;
            c136456aY.A07 = c136526af.A00(c60u.A03, c60u.A05);
            c136456aY.A0A = str;
            C136456aY.A03(c136456aY, z2, false);
        }
        if (z3) {
            C1H4 c1h42 = c136456aY.A00;
            if (c1h4 == null) {
                if (c1h42 == null) {
                    return;
                }
            } else if (c1h4.isEquivalentTo((C1GB) c1h42) && !z) {
                return;
            }
            c136456aY.A00 = c1h4;
            C136456aY.A03(c136456aY, z2, false);
        }
    }
}
