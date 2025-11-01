package p000X;

import android.content.Context;
import android.os.MessageQueue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.classmarkers.ClassMarkerLoader;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.MessagingInteractionStateManager;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.msys.mci.ExecutionLogger;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1GG, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1GG implements MessageQueue.IdleHandler {
    public final /* synthetic */ MessagingPerformanceLogger A00;

    public C1GG(MessagingPerformanceLogger messagingPerformanceLogger) {
        this.A00 = messagingPerformanceLogger;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    @Override // android.os.MessageQueue.IdleHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean queueIdle() {
        boolean z;
        final MessagingPerformanceLogger messagingPerformanceLogger = this.A00;
        C0M4 c0m4 = messagingPerformanceLogger.A0A.A00;
        if (((InterfaceC88614Az) c0m4.get()).BYM() && ((InterfaceC88614Az) c0m4.get()).BVQ()) {
            z = true;
            if (((InterfaceC88614Az) c0m4.get()).BcA()) {
            }
        } else {
            z = false;
        }
        if (z) {
            MessagingPerformanceLogger.A0K(messagingPerformanceLogger, "caught_on_idle", "true", MessagingPerformanceLogger.A0f);
            if (((C1GO) messagingPerformanceLogger.A0C.A00.get()).A0E() != TriState.UNSET) {
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                messagingPerformanceLogger.A03 = new Runnable() { // from class: X.4cA
                    public static final String __redex_internal_original_name = "MessagingPerformanceLogger$endLogRunnable$1$queueIdle$1";

                    @Override // java.lang.Runnable
                    public final void run() throws ClassNotFoundException {
                        messagingPerformanceLogger.A03 = null;
                        C1GG c1gg = this;
                        FbUserSession fbUserSession2 = fbUserSessionA06;
                        MessagingPerformanceLogger messagingPerformanceLogger2 = c1gg.A00;
                        MessagingPerformanceLogger.A0E(fbUserSession2, messagingPerformanceLogger2, "broadcast", (short) 12);
                        MessagingPerformanceLogger.A0D(fbUserSession2, messagingPerformanceLogger2, "broadcast", (short) 12);
                        if (messagingPerformanceLogger2.A0t() && ((C1GO) C273418w.A0D(messagingPerformanceLogger2.A0C)).A0E() == TriState.YES) {
                            StartupStateMachine startupStateMachineA08 = MessagingPerformanceLogger.A08(messagingPerformanceLogger2);
                            synchronized (startupStateMachineA08) {
                                startupStateMachineA08.A00 = 2;
                            }
                            messagingPerformanceLogger2.A0a = true;
                            ((C28291Dn) C273418w.A0D(messagingPerformanceLogger2.A0H)).A02(AnonymousClass001.A08("background_started"));
                            ClassMarkerLoader.loadIsNotColdStartRunMarker();
                            MessagingPerformanceLogger.A0L(messagingPerformanceLogger2, (short) 216);
                            MessagingPerformanceLogger.A09(messagingPerformanceLogger2).markerDrop(5505027);
                            MessagingPerformanceLogger.A06(messagingPerformanceLogger2).A02("", MessagingPerformanceLogger.A02(messagingPerformanceLogger2).now(), (short) 216);
                            MessagingPerformanceLogger.A09(messagingPerformanceLogger2).markerDrop(5537534);
                            MessagingPerformanceLogger.A0I(messagingPerformanceLogger2, 5505190);
                            MessagingPerformanceLogger.A0H(messagingPerformanceLogger2, 5505190);
                            MessagingPerformanceLogger.A09(messagingPerformanceLogger2).markerEnd(5505190, (short) 2);
                        } else {
                            messagingPerformanceLogger2.A0Y(fbUserSession2, "broadcast", (short) 12);
                        }
                        MessagingPerformanceLogger.A09(messagingPerformanceLogger2).endAllInstancesOfMarker(5505190, (short) 12);
                        MessagingPerformanceLogger.A09(messagingPerformanceLogger2).dropAllInstancesOfMarker(5505238);
                        C102184ps c102184psA03 = MessagingPerformanceLogger.A03(messagingPerformanceLogger2);
                        C24750yX.A0G(fbUserSession2, 0);
                        Set set = c102184psA03.A08;
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            C102184ps.A03(c102184psA03, AnonymousClass001.A0h(it));
                        }
                        C102184ps.A00(c102184psA03).endAllInstancesOfMarker(5505076, (short) 12);
                        C102184ps.A00(c102184psA03).endAllInstancesOfMarker(231283540, (short) 12);
                        set.clear();
                        c102184psA03.A05.clear();
                        C273418w.A0G(c102184psA03.A03);
                        C102424qM.A00.clear();
                        ((MessagingInteractionStateManager) C273418w.A0D(messagingPerformanceLogger2.A0I)).A01(5505034, messagingPerformanceLogger2.A00, (short) 12);
                        int[] iArr = MessagingPerformanceLogger.A0h;
                        int i = 0;
                        do {
                            MessagingPerformanceLogger.A09(messagingPerformanceLogger2).endAllInstancesOfMarker(iArr[i], (short) 12);
                            i++;
                        } while (i < 2);
                        MessagingPerformanceLogger.A09(messagingPerformanceLogger2).markerEnd(5505186, (short) 12);
                        messagingPerformanceLogger2.A02 = null;
                    }
                };
                messagingPerformanceLogger.A04 = new Runnable() { // from class: X.4cB
                    public static final String __redex_internal_original_name = "MessagingPerformanceLogger$endLogRunnable$1$queueIdle$2";

                    @Override // java.lang.Runnable
                    public final void run() {
                        messagingPerformanceLogger.A04 = null;
                        C94784cC c94784cCA04 = MessagingPerformanceLogger.A04(this.A00);
                        C4DQ c4dqA00 = C94784cC.A00(c94784cCA04);
                        if (c4dqA00.A00) {
                            C273418w.A0C(c4dqA00.A08).endAllInstancesOfMarker(937177503, (short) 12);
                            c4dqA00.A00 = false;
                            c4dqA00.A01 = false;
                            C273418w.A0G(c4dqA00.A0A);
                            C141046ik.A00.clear();
                            C273418w.A0G(c4dqA00.A05);
                            ExecutionLogger.activeFlowMarkerStart(937177503);
                        }
                        C94784cC.A01(c94784cCA04).endAllInstancesOfMarker(5505032, (short) 12);
                        c94784cCA04.A03.A00.get();
                        C5KG.A01.clear();
                        C5KG.A00.clear();
                        C5KG.A02.clear();
                        C5KG.A03.clear();
                    }
                };
                C0M4 c0m42 = messagingPerformanceLogger.A09.A00;
                ((C1CI) c0m42.get()).A08(messagingPerformanceLogger.A04, 60000L);
                ((C1CI) c0m42.get()).A08(messagingPerformanceLogger.A03, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerPoint(5505027, "Idle_detected");
                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerPoint(5505028, "Idle_detected");
                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerPoint(5505026, "Idle_detected");
                C94784cC c94784cCA04 = MessagingPerformanceLogger.A04(messagingPerformanceLogger);
                C24750yX.A0G(fbUserSessionA06, 0);
                C94784cC.A01(c94784cCA04).markerPoint(5505032, "Idle_detected");
                ((QuickPerformanceLogger) C94784cC.A00(c94784cCA04).A08.A00.get()).markerPoint(937177503, "Idle_detected");
                messagingPerformanceLogger.A07 = false;
                return false;
            }
        }
        return true;
    }
}
