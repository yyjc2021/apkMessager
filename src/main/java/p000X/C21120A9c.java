package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.A9c, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21120A9c implements InterfaceC22086AfT {
    public final /* synthetic */ InterfaceC22086AfT A00;
    public final /* synthetic */ InterfaceC22086AfT A01;
    public final /* synthetic */ C8E4 A02;
    public final /* synthetic */ List A03;

    public C21120A9c(InterfaceC22086AfT interfaceC22086AfT, InterfaceC22086AfT interfaceC22086AfT2, C8E4 c8e4, List list) {
        this.A02 = c8e4;
        this.A03 = list;
        this.A01 = interfaceC22086AfT;
        this.A00 = interfaceC22086AfT2;
    }

    @Override // p000X.InterfaceC22086AfT
    public void onError(Throwable th) throws InterruptedException {
        this.A02.A07(new AFZ(this.A00, th, 1));
    }

    @Override // p000X.InterfaceC22086AfT
    public void onSuccess() {
        C8E4 c8e4 = this.A02;
        List list = this.A03;
        InterfaceC22086AfT interfaceC22086AfT = this.A01;
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC22248AiS interfaceC22248AiS = (InterfaceC22248AiS) c8e4.A06.get(((InterfaceC22014AeC) it.next()).BLP());
            if (interfaceC22248AiS != null && interfaceC22248AiS.BW2()) {
                InterfaceC22012AeA interfaceC22012AeAB3n = interfaceC22248AiS.B3n();
                if (interfaceC22012AeAB3n == null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("One of the configured tracks ");
                    sbA0k.append(interfaceC22248AiS.BLP());
                    interfaceC22086AfT.onError(new C9TU(21002, AnonymousClass001.A0e(" has null Output MediaFormatProvider", sbA0k)));
                    return;
                }
                mapA0w.put(interfaceC22248AiS.BLP(), interfaceC22012AeAB3n);
            }
        }
        C8EC c8ec = c8e4.A04;
        c8ec.A04 = mapA0w;
        c8ec.A05(C8EC.A0O);
        c8ec.A0M = false;
        interfaceC22086AfT.onSuccess();
    }
}
