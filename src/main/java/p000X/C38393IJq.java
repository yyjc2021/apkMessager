package p000X;

import java.util.BitSet;

/* renamed from: X.IJq */
/* loaded from: classes8.dex */
public final class C38393IJq extends AbstractC88894Cm {
    public C41681s6 A00;
    public C38677IUs A01;
    public BitSet A02;
    public String[] A03;

    public static C38677IUs A06(C41681s6 c41681s6, InterfaceC44641L0b interfaceC44641L0b) {
        C38393IJq c38393IJqA05 = C38677IUs.A05(c41681s6);
        c38393IJqA05.A2P(interfaceC44641L0b);
        return c38393IJqA05.A2N();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C38677IUs A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(InterfaceC44641L0b interfaceC44641L0b) {
        this.A01.A02 = interfaceC44641L0b;
        this.A02.set(0);
    }
}
