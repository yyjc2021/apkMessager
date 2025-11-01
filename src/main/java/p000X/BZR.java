package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZR extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22502Amg A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    @NeverInline
    /* renamed from: A2O */
    public C22502Amg A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    @NeverInline
    public void A2P(C1GB c1gb) {
        this.A01.A02 = AbstractC165627oS.A0U(c1gb);
        this.A02.set(1);
    }

    @NeverInline
    public void A2Q(InterfaceC165457nz interfaceC165457nz) {
        this.A01.A05 = interfaceC165457nz;
        this.A02.set(2);
    }

    @NeverInline
    public void A2R(InterfaceC12750aj interfaceC12750aj) {
        this.A01.A06 = interfaceC12750aj;
        this.A02.set(0);
    }
}
