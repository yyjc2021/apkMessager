package p000X;

import java.util.Iterator;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes5.dex */
public final class AFY implements InterfaceC22013AeB {

    /* renamed from: $t */
    public final int f800$t;
    public final Object A00;
    public final Object A01;

    public AFY(Object obj, Object obj2, int i) {
        this.f800$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC22013AeB
    public void C61() {
        switch (this.f800$t) {
            case 0:
                ((CountDownLatch) this.A01).countDown();
                break;
            case 1:
                C8E4 c8e4 = (C8E4) this.A00;
                C8E5 c8e5 = c8e4.A0B;
                c8e5.A00 = null;
                Thread threadCurrentThread = Thread.currentThread();
                if (c8e5.equals(threadCurrentThread.getUncaughtExceptionHandler())) {
                    threadCurrentThread.setUncaughtExceptionHandler(c8e5.A01);
                }
                c8e4.A00 = 4;
                C8E4.A03(c8e4, C0RG.A0u);
                Iterator itA0u = C18O.A0u(c8e4.A06);
                while (itA0u.hasNext()) {
                    ((InterfaceC22248AiS) itA0u.next()).release();
                }
                c8e4.A0C = null;
                c8e4.A01 = 0L;
                c8e4.A00 = 5;
                InterfaceC22013AeB interfaceC22013AeB = (InterfaceC22013AeB) this.A01;
                if (interfaceC22013AeB != null) {
                    interfaceC22013AeB.C61();
                    break;
                }
                break;
            default:
                ((InterfaceC22086AfT) this.A01).onError(new C9TU(20004, AbstractC10760Rg.A0k("prepareRecordingVideo can't be called in ", AbstractC52934Pvw.A00(((C8E4) this.A00).A05), " state")));
                break;
        }
    }
}
