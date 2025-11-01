package p000X;

import java.util.BitSet;

/* renamed from: X.IJp */
/* loaded from: classes8.dex */
public final class C38392IJp extends AbstractC88894Cm {
    public C41681s6 A00;
    public C38688IVd A01;
    public BitSet A02;
    public String[] A03;

    public static C38688IVd A06(C38392IJp c38392IJp) {
        AbstractC88894Cm.A01(c38392IJp.A02, c38392IJp.A03);
        c38392IJp.A0D();
        return c38392IJp.A01;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        return A06(this);
    }

    public void A2O(InterfaceC50589Ob5 interfaceC50589Ob5) {
        this.A01.A0G = interfaceC50589Ob5;
        this.A02.set(0);
    }
}
