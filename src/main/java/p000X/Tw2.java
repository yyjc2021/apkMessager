package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class Tw2 implements Runnable {
    public static final String __redex_internal_original_name = "ResultChoreographerData$internalObserver$1$receiveAdditional$2";
    public final /* synthetic */ C59175Tjd A00;
    public final /* synthetic */ C59177Tjf A01;
    public final /* synthetic */ InterfaceC22249AiT A02;

    public Tw2(C59175Tjd c59175Tjd, C59177Tjf c59177Tjf, InterfaceC22249AiT interfaceC22249AiT) {
        this.A00 = c59175Tjd;
        this.A02 = interfaceC22249AiT;
        this.A01 = c59177Tjf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayListA0v;
        C59175Tjd c59175Tjd = this.A00;
        InterfaceC22249AiT interfaceC22249AiT = this.A02;
        List list = c59175Tjd.A00.A01;
        if (!list.isEmpty()) {
            synchronized (list) {
                arrayListA0v = AnonymousClass001.A0v(list);
            }
            Iterator it = arrayListA0v.iterator();
            while (it.hasNext()) {
                ((InterfaceC163837l8) it.next()).ClC(interfaceC22249AiT);
            }
        }
        this.A01.A07 = null;
    }
}
