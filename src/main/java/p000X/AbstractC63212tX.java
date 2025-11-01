package p000X;

import com.facebook.perf.background.BackgroundStartupDetector;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.2tX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC63212tX {
    public static void A00(C1Oq c1Oq, C1VX c1vx, String str) {
        C24750yX.A0G(str, 0);
        c1vx.A03 = str;
        c1Oq.A0A(c1vx.A02());
    }

    public void A01(int i) {
        AnonymousClass473 anonymousClass473A0K;
        if (this instanceof C63142tO) {
            C63142tO c63142tO = (C63142tO) this;
            switch (c63142tO.f220$t) {
                case 1:
                    C1Oq c1Oq = (C1Oq) c63142tO.A01;
                    c1Oq.A0G.set(null);
                    InterfaceC19400o0 interfaceC19400o0 = c1Oq.A0A;
                    C24750yX.A0G(interfaceC19400o0, 0);
                    BackgroundStartupDetector.listeners.remove(interfaceC19400o0);
                    ((C1SK) C273418w.A0D(c1Oq.A03)).A01(c1Oq.A09);
                    AtomicReference atomicReference = c1Oq.A0H;
                    Future future = (Future) atomicReference.get();
                    if (future != null) {
                        future.cancel(true);
                    }
                    atomicReference.getAndSet(null);
                    ((C1SL) C273418w.A0D(c1Oq.A05)).A01();
                    return;
                case 2:
                    C31551Vi c31551Vi = (C31551Vi) c63142tO.A01;
                    C06W c06w = c31551Vi.A07;
                    InterfaceC09490Kz interfaceC09490Kz = c31551Vi.A06;
                    C24750yX.A0G(interfaceC09490Kz, 0);
                    List list = c06w.A01;
                    synchronized (list) {
                        list.remove(interfaceC09490Kz);
                    }
                    anonymousClass473A0K = (AnonymousClass473) c63142tO.A00;
                    break;
                default:
                    return;
            }
        } else if (this instanceof C34A) {
            C34A c34a = (C34A) this;
            switch (c34a.f292$t) {
                case 0:
                    C1P7 c1p7 = (C1P7) c34a.A00;
                    c1p7.A03.set(false);
                    if (i == 2305672) {
                        C273418w.A0I(c1p7.A01, 2305672);
                        return;
                    }
                    return;
                case 1:
                    C1OI c1oi = (C1OI) c34a.A00;
                    c1oi.A01 = true;
                    c1oi.A00 = null;
                    return;
                case 2:
                    ((C1VK) c34a.A00).A00 = null;
                    return;
                default:
                    anonymousClass473A0K = C18P.A0K();
                    break;
            }
        } else {
            return;
        }
        C31561Vj.A00((C31561Vj) AbstractC29061Hl.A06(anonymousClass473A0K, 68514));
    }

    public void A02(int i, short s) {
        A01(i);
    }
}
