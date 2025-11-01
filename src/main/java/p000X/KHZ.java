package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class KHZ implements InterfaceC44539KyL {
    @Override // p000X.InterfaceC44539KyL
    public void CRW() {
        if (this instanceof C39257Ikb) {
            C42348K4b c42348K4b = ((C39257Ikb) this).A00;
            c42348K4b.A0v = false;
            ImmutableList immutableList = c42348K4b.A0W.A01;
            if (immutableList == null || immutableList.isEmpty()) {
                return;
            }
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                C42348K4b.A0C(c42348K4b, AbstractC36435HSq.A0w(it));
            }
            return;
        }
        if (this instanceof C39258Ikc) {
            C39258Ikc c39258Ikc = (C39258Ikc) this;
            Set<InterfaceC44550KyW> set = c39258Ikc.A00;
            for (InterfaceC44550KyW interfaceC44550KyW : set) {
                if (set.contains(interfaceC44550KyW)) {
                    interfaceC44550KyW.CRV();
                }
            }
            AbstractC37306Hn0 abstractC37306Hn0 = c39258Ikc.A01;
            abstractC37306Hn0.A07 = !abstractC37306Hn0.A0H ? C0RG.A00 : C0RG.A0C;
        }
    }
}
