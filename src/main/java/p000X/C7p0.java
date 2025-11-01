package p000X;

/* renamed from: X.7p0, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7p0 implements InterfaceC44631Kzp {
    public final InterfaceC22133AgJ A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    public C7p0(InterfaceC22133AgJ interfaceC22133AgJ, boolean z, boolean z2, boolean z3) {
        this.A00 = interfaceC22133AgJ;
        this.A03 = z;
        this.A01 = z2;
        this.A02 = z3;
    }

    @Override // p000X.InterfaceC44631Kzp
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        if (this.A03) {
            return false;
        }
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        if (this.A00.BWl(interfaceC164647mX) || AbstractC170067wz.A00(c131016Ek.A01)) {
            return false;
        }
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        if (abstractC187088rA.A0F) {
            return this.A01;
        }
        Integer num = abstractC187088rA.A05.A05;
        if (num == null || num == C0RG.A07) {
            return true;
        }
        return this.A02;
    }

    public C7p0() {
        this(C148056vG.A00, false, false, true);
    }
}
