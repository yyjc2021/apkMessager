package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Tjd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59175Tjd implements InterfaceC163837l8 {
    public final /* synthetic */ C59177Tjf A00;

    public C59175Tjd(C59177Tjf c59177Tjf) {
        this.A00 = c59177Tjf;
    }

    @Override // p000X.InterfaceC163837l8
    public /* bridge */ /* synthetic */ void ClC(Object obj) {
        InterfaceC22249AiT interfaceC22249AiT = (InterfaceC22249AiT) obj;
        C24750yX.A0G(interfaceC22249AiT, 0);
        C59177Tjf c59177Tjf = this.A00;
        c59177Tjf.A06 = interfaceC22249AiT;
        if (interfaceC22249AiT.Awf() != 0) {
            c59177Tjf.A03.incrementAndGet();
            Runnable runnable = c59177Tjf.A07;
            if (runnable != null) {
                c59177Tjf.A00.Co1(runnable);
            }
            c59177Tjf.A07 = new Tw2(this, c59177Tjf, interfaceC22249AiT);
            c59177Tjf.A00.Chr(c59177Tjf.A07, "receiveAdditional");
        }
    }

    @Override // p000X.InterfaceC163837l8
    public /* bridge */ /* synthetic */ void ClG(Object obj) {
        ArrayList arrayListA0v;
        InterfaceC22249AiT interfaceC22249AiT = (InterfaceC22249AiT) obj;
        C59177Tjf c59177Tjf = this.A00;
        c59177Tjf.A06 = interfaceC22249AiT;
        if (interfaceC22249AiT != null && interfaceC22249AiT.Awf() == 0) {
            interfaceC22249AiT = null;
        }
        List list = c59177Tjf.A01;
        if (list.isEmpty()) {
            return;
        }
        synchronized (list) {
            arrayListA0v = AnonymousClass001.A0v(list);
        }
        Iterator it = arrayListA0v.iterator();
        while (it.hasNext()) {
            ((InterfaceC163837l8) it.next()).ClG(interfaceC22249AiT);
        }
    }
}
