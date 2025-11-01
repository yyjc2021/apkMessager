package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.HaH */
/* loaded from: classes8.dex */
public final class C36606HaH {
    public final Object A00 = AnonymousClass001.A0S();
    public final List A01 = AnonymousClass001.A0u(1);

    public final RunnableC36607HaI A00(InterfaceC44378Kvg interfaceC44378Kvg) {
        C36608HaJ c36608HaJ = new C36608HaJ(interfaceC44378Kvg, new C36872Heh(this, 28));
        synchronized (this.A00) {
            this.A01.add(c36608HaJ);
        }
        return new RunnableC36607HaI(c36608HaJ);
    }

    public final void A01(Object obj) {
        List listA0m;
        synchronized (this.A00) {
            listA0m = AbstractC12100Xa.A0m(this.A01);
        }
        Iterator it = listA0m.iterator();
        while (it.hasNext()) {
            InterfaceC44378Kvg interfaceC44378Kvg = ((C36608HaJ) it.next()).A01;
            if (interfaceC44378Kvg != null) {
                interfaceC44378Kvg.CV0(obj);
            }
        }
    }
}
