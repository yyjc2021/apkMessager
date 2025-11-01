package p000X;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public abstract class EGB {
    public final Set A00 = ECH.A16();

    public final void A03() {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            A04((HRT) it.next());
        }
    }

    public void A04(HRT hrt) {
        if (this instanceof AbstractC32132EzW) {
            AbstractC32132EzW abstractC32132EzW = (AbstractC32132EzW) this;
            abstractC32132EzW.A00.BDZ((InterfaceC36417HRx) hrt, ((EUE) abstractC32132EzW).A00);
        } else {
            if (!(this instanceof C32127EzR)) {
                AbstractC32131EzV abstractC32131EzV = (AbstractC32131EzV) this;
                abstractC32131EzV.A00.AXS((AbstractC21115A8x) hrt, ((EUE) abstractC32131EzV).A00);
                return;
            }
            C32127EzR c32127EzR = (C32127EzR) this;
            AbstractC21115A8x abstractC21115A8x = (AbstractC21115A8x) hrt;
            C24750yX.A0G(abstractC21115A8x, 0);
            C273418w.A0G(c32127EzR.A02);
            if (C31351Sk.A04(c32127EzR.A00)) {
                c32127EzR.A03.AXT(new C34585Gbw(abstractC21115A8x, c32127EzR));
            }
        }
    }

    public final void A05(Throwable th) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((HRT) it.next()).onError(th);
        }
    }

    public void A06(HRT hrt) {
        this.A00.remove(hrt);
    }
}
