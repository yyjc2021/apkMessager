package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.OfflineMutationsManager;
import com.facebook.inject.FbInjector;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public final class ODN implements Runnable {
    public static final String __redex_internal_original_name = "OfflineMutationsRetryJobLogic$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC50450OTf A01;
    public final /* synthetic */ LX1 A02;

    public ODN(FbUserSession fbUserSession, InterfaceC50450OTf interfaceC50450OTf, LX1 lx1) {
        this.A02 = lx1;
        this.A00 = fbUserSession;
        this.A01 = interfaceC50450OTf;
    }

    @Override // java.lang.Runnable
    public void run() {
        OfflineMutationsManager offlineMutationsManager = (OfflineMutationsManager) this.A02.A00.get();
        FbUserSession fbUserSession = this.A00;
        InterfaceC50450OTf interfaceC50450OTf = this.A01;
        FbInjector.A00();
        synchronized (offlineMutationsManager) {
            AtomicBoolean atomicBoolean = offlineMutationsManager.A0A;
            atomicBoolean.set(true);
            C2XC c2xcA03 = offlineMutationsManager.A06.A03(fbUserSession, C0RG.A0C);
            if (c2xcA03 == null) {
                atomicBoolean.set(false);
                interfaceC50450OTf.CAi(!r1.A02().isEmpty());
                C18960nH.A04(OfflineMutationsManager.class, "Queue already in use");
            } else {
                C1E6.A0C(offlineMutationsManager.A07, L9u.A00(interfaceC50450OTf, offlineMutationsManager, 14), c2xcA03);
            }
        }
    }
}
