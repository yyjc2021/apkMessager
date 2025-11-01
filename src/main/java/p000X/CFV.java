package p000X;

/* loaded from: classes6.dex */
public final class CFV extends AbstractC1521779z {

    /* renamed from: $t */
    public final int f1136$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CFV(int i, Object obj, Object obj2, Object obj3) {
        super(false);
        this.f1136$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    @Override // p000X.HVH
    public Class A05() {
        return C6IN.class;
    }

    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        int i = this.f1136$t;
        C6IN c6in = (C6IN) interfaceC21871Abq;
        C24750yX.A0G(c6in, 0);
        C6IX c6ix = c6in.A01;
        C6IX c6ix2 = C6IX.A08;
        if (i == 0) {
            if (c6ix == c6ix2 && C24750yX.areEqual(AbstractC22352AkD.A0n(this.A00), this.A02)) {
                AbstractC22352AkD.A1T(this.A01);
                return;
            }
            return;
        }
        if (c6ix == c6ix2) {
            AbstractC22352AkD.A1T(this.A01);
            C25145BrC c25145BrC = (C25145BrC) this.A02;
            if (c25145BrC.A0A.A0A) {
                c25145BrC.A0C.CGW();
            }
            c25145BrC.A09.A09(2, c25145BrC.A07.A09);
            return;
        }
        if (c6ix == C6IX.A06) {
            C25145BrC c25145BrC2 = (C25145BrC) this.A02;
            if (c25145BrC2.A0A.A0A) {
                c25145BrC2.A0C.CGZ();
            }
            c25145BrC2.A09.A0A(c25145BrC2.A07.A09, 2);
        }
    }
}
