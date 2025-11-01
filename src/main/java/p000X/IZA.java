package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class IZA extends AbstractC41979JtA {
    public List A00;

    @Override // p000X.AbstractC41979JtA
    public void A0B() {
        KD2.A01(this);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            AbstractC36435HSq.A0u(it).A0B();
        }
    }

    @Override // p000X.AbstractC41979JtA
    public void A0H(C6HZ c6hz, JZM jzm) {
        C24750yX.A0I(c6hz, jzm);
        A0I(c6hz, jzm);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            AbstractC36435HSq.A0u(it).A0H(c6hz, jzm);
        }
    }

    @Override // p000X.AbstractC41979JtA
    public void A0K(C6HZ c6hz, JZM jzm, boolean z) {
        C24750yX.A0G(c6hz, 1);
        A0I(c6hz, jzm);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            AbstractC36435HSq.A0u(it).A0K(c6hz, jzm, z);
        }
    }

    public final void A0S() {
        List list = this.A00;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC36435HSq.A0u(it).A09();
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AbstractC36435HSq.A0u(it2).A0I(A06(), KD2.A00(this.A05));
        }
    }

    public final void A0T(AbstractC41979JtA abstractC41979JtA) {
        if (abstractC41979JtA.A01 != null) {
            throw AnonymousClass001.A0L("Overlay already has a parent");
        }
        this.A00.add(abstractC41979JtA);
        abstractC41979JtA.A01 = this;
    }
}
