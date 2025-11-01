package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.0UN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0UN extends AbstractC09230Jo {
    public Iterable A00;

    @Override // p000X.AbstractC09230Jo
    public Object A05(C4KY c4ky, InterfaceC09350Kg interfaceC09350Kg) {
        C0BA c0ba = new C0BA(c4ky);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            AbstractC42681u7.A02(null, null, new C0UO(null, (InterfaceC17500kW) it.next(), c0ba), c4ky, 3);
        }
        return C0Es.A00;
    }

    @Override // p000X.AbstractC09230Jo
    public C4CZ A07(C4D0 c4d0) {
        return AbstractC85313yE.A01(this.A02, new C07390Aq(null, this), c4d0, super.A00);
    }

    @Override // p000X.AbstractC09230Jo
    public AbstractC09230Jo A09(Integer num, InterfaceC09530Lf interfaceC09530Lf, int i) {
        Iterable iterable = this.A00;
        C0UN c0un = new C0UN(num, interfaceC09530Lf, i);
        c0un.A00 = iterable;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0un;
    }
}
