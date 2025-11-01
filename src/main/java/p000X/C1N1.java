package p000X;

import com.facebook.fbservice.service.BlueServiceLogic;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* renamed from: X.1N1 */
/* loaded from: classes2.dex */
public final class C1N1 implements C4E3 {
    public final Runnable A03 = new Runnable() { // from class: X.1N2
        public static final String __redex_internal_original_name = "BlueServiceIdleCleanupQueueHook$1";

        public C1N2() {
        }

        /* JADX WARN: Removed duplicated region for block: B:63:0x0036  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            boolean z;
            C1N1 c1n1 = this.A00;
            synchronized (c1n1) {
            }
            BlueServiceLogic blueServiceLogic = (BlueServiceLogic) c1n1.A02.get();
            int iA03 = C0DX.A03(-1014122454);
            synchronized (blueServiceLogic.A0A) {
                try {
                    Iterator itA0u = C18O.A0u(blueServiceLogic.A0B);
                    while (itA0u.hasNext()) {
                        C1El c1El = (C1El) itA0u.next();
                        synchronized (c1El) {
                            if (c1El.A0F.isEmpty()) {
                                z = c1El.A00 == null;
                            }
                        }
                        if (z) {
                            c1El.A01();
                            itA0u.remove();
                        }
                    }
                } catch (Throwable th) {
                    C0DX.A09(-674496362, iA03);
                    throw th;
                }
            }
            C0DX.A09(1808006028, iA03);
        }
    };
    public final Runnable A05 = new Runnable() { // from class: X.1N3
        public static final String __redex_internal_original_name = "BlueServiceIdleCleanupQueueHook$2";

        public C1N3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1N1 c1n1 = this.A00;
            ((InterfaceC88614Az) c1n1.A00.get()).DDn(C0RG.A0N, c1n1.A03, "BlueServiceIdleCleanupQueueHook.deleteIdleQueues", (ExecutorService) c1n1.A01.get());
        }
    };
    public final C0M4 A02 = new C271818c(16478);
    public final C0M4 A01 = new C271818c(16431);
    public final C0M4 A00 = new C271818c(147528);
    public final C0M4 A04 = new C271818c(16477);

    @Override // p000X.C4E3
    public void CIX(C30251Mw c30251Mw, ImmutableList immutableList, Class cls, long j, long j2, long j3) {
    }

    @Override // p000X.C4E3
    public void CIZ(C30251Mw c30251Mw, Class cls) {
    }

    @Override // p000X.C4E3
    public void CNf() {
        this.A04.get();
    }
}
