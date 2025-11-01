package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class QMo {
    public final List A00 = AnonymousClass001.A0t();

    public final void A00(InterfaceC55845Rqs interfaceC55845Rqs) {
        if (interfaceC55845Rqs instanceof InterfaceC56218RyM) {
            this.A00.add(interfaceC55845Rqs);
        } else if (interfaceC55845Rqs instanceof RZH) {
            Iterator it = ((RZH) interfaceC55845Rqs).A00.iterator();
            while (it.hasNext()) {
                this.A00.add(it.next());
            }
        }
    }
}
