package p000X;

import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1gU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35731gU {
    public final C35711gS A00;

    public C35731gU(C35711gS c35711gS) {
        this.A00 = c35711gS;
    }

    public void A00(boolean z) {
        C35721gT c35721gT = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c35721gT.A02;
        c1ye.A05("messaging.tray.itemsupplierstrategy.TrayItemSupplierStrategyInterfaceSpec", "setUserVisible");
        try {
            if (C35721gT.A00(c35721gT)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.tray.strategy.itemsupplier.PlatformedTrayInboxUnitItemSupplierStrategyImpl", "setUserVisible");
                try {
                    try {
                        C35911gp c35911gp = ((C35871gl) ((C35831gh) c35721gT.A00.A04.A00.get()).A02.A00.get()).A01;
                        if (c35911gp == null) {
                            C24750yX.A0O("trayListItemLoaderInterface");
                            throw C0RU.createAndThrow();
                        }
                        C35901go c35901go = c35911gp.A00.A00;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye2 = c35901go.A0K;
                        c1ye2.A05("messaging.tray.loader.TrayListItemLoaderInterfaceSpec", "setUserVisible");
                        try {
                            if (C35901go.A06(c35901go)) {
                                atomicInteger.getAndIncrement();
                                c1ye2.A04("messaging.tray.loader.presence.TrayPresenceLoaderImpl", "setUserVisible");
                                try {
                                    try {
                                        C36161hH c36161hH = c35901go.A07.A04.A05;
                                        ((AnonymousClass214) c36161hH.A0E.get()).A02("InboxActiveNowController", "setUserVisible(%s)", Boolean.valueOf(z));
                                        if (z != c36161hH.A06 || z) {
                                            c36161hH.A06 = z;
                                            C36161hH.A01(c36161hH);
                                            C36161hH.A00(c36161hH);
                                        }
                                        long j = c1ye2.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A18(c1ye2);
                                    throw th;
                                }
                            }
                            if (C35901go.A03(c35901go)) {
                                atomicInteger.getAndIncrement();
                                c1ye2.A04("messaging.tray.loader.montage.TrayMontageLoaderImpl", "setUserVisible");
                                long j2 = c1ye2.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                            }
                            c1ye2.A00();
                            long j3 = c1ye.A00;
                            if (Systrace.A0F(j3)) {
                                C0CT.A00(j3, 820237276);
                            }
                        } catch (Throwable th2) {
                            c1ye2.A00();
                            throw th2;
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                } catch (Throwable th3) {
                    C18P.A18(c1ye);
                    throw th3;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
