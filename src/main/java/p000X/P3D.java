package p000X;

import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P3D extends P3E implements InterfaceC56162Rx1 {
    public C54043Qmt A00;
    public final C8F9 A01;
    public final InterfaceC55954RtA A02;
    public final AtomicBoolean A03;

    public P3D(InterfaceC56103Rvt interfaceC56103Rvt) {
        ((P3E) this).A00 = interfaceC56103Rvt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = AbstractC50863Ofy.A0U();
        this.A02 = new R8W(this, 1);
        this.A03 = new AtomicBoolean();
    }

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        C54043Qmt c54043Qmt = ((P2Y) ((InterfaceC56133RwY) ((P3E) this).A00.AfJ(InterfaceC56133RwY.A00))).A02;
        this.A00 = c54043Qmt;
        InterfaceC55954RtA interfaceC55954RtA = this.A02;
        interfaceC55954RtA.hashCode();
        c54043Qmt.A0N.A01(interfaceC55954RtA);
        P3F p3f = InterfaceC56152Rwr.A00;
        if (((P3E) this).A00.BVx(p3f)) {
            ((InterfaceC56152Rwr) ((P3E) this).A00.AfJ(p3f)).A7O(new QFS(this));
        }
    }

    @Override // p000X.InterfaceC56163Rx2
    public P3A Auu() {
        return InterfaceC56162Rx1.A01;
    }
}
