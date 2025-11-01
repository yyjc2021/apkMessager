package p000X;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes9.dex */
public final class O3U implements OVT {

    /* renamed from: $t */
    public final int f2981$t;
    public final Object A00;

    public O3U(Object obj, int i) {
        this.f2981$t = i;
        this.A00 = obj;
    }

    @Override // p000X.OVT
    public final void BwU(AnonymousClass416 anonymousClass416) throws IOException {
        InterfaceC09350Kg interfaceC09350Kg;
        Object objA0u;
        switch (this.f2981$t) {
            case 0:
                AnonymousClass994 anonymousClass994 = (AnonymousClass994) this.A00;
                C48c c48cA0A = C273418w.A0A(anonymousClass994.A0C);
                c48cA0A.CkB(AbstractC103204s7.A0J, System.currentTimeMillis());
                c48cA0A.commit();
                C208749vw c208749vw = anonymousClass994.A02;
                if (c208749vw != null) {
                    C8G2 c8g2 = c208749vw.A00;
                    C8G2.A02(c8g2);
                    InterfaceC22020AeI interfaceC22020AeI = c8g2.A0L;
                    if (interfaceC22020AeI != null) {
                        interfaceC22020AeI.Bsh();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ((CountDownLatch) this.A00).countDown();
                return;
            case 2:
                C24750yX.A0G(anonymousClass416, 0);
                if (anonymousClass416.A0F()) {
                    Object objA05 = anonymousClass416.A05();
                    C24750yX.A0C(objA05);
                    List list = (List) objA05;
                    C60742pC c60742pC = (C60742pC) this.A00;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        C60742pC.A03(c60742pC, (C3LD) list.get(i), false);
                    }
                }
                C60742pC c60742pC2 = (C60742pC) this.A00;
                synchronized (c60742pC2) {
                    c60742pC2.A07 = true;
                    c60742pC2.A02 = false;
                    c60742pC2.A05 = false;
                }
                C60742pC.A02(c60742pC2);
                return;
            default:
                Exception excA04 = anonymousClass416.A04();
                if (excA04 == null) {
                    boolean z = anonymousClass416.A05;
                    Object obj = this.A00;
                    if (z) {
                        ((InterfaceC89104Dm) obj).ADx(null);
                        return;
                    } else {
                        interfaceC09350Kg = (InterfaceC09350Kg) obj;
                        objA0u = anonymousClass416.A05();
                    }
                } else {
                    interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                    objA0u = AbstractC22352AkD.A0u(excA04);
                }
                interfaceC09350Kg.resumeWith(objA0u);
                return;
        }
    }
}
