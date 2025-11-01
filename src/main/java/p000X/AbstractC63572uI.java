package p000X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.2uI */
/* loaded from: classes2.dex */
public abstract class AbstractC63572uI {
    public final C1P1 A00 = new C1P1(20);
    public final CopyOnWriteArrayList A01 = new CopyOnWriteArrayList();

    public void A00(InterfaceC75293co interfaceC75293co) {
        Iterator it;
        synchronized (this) {
            this.A00.A04(interfaceC75293co);
            it = this.A01.iterator();
        }
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onAddEvent");
        }
    }
}
