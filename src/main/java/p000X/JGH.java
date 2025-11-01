package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.instagram.direct.modularsync.orchestrator.MDCoreResnapshotHandler;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JGH {
    public static final void A00(JQx jQx, AbstractC40252J6p abstractC40252J6p, InterfaceC44158Ks2 interfaceC44158Ks2, InterfaceC44159Ks3 interfaceC44159Ks3, Boolean bool, Function1 function1, Function1 function12, C4D0 c4d0, int i) {
        long j;
        C43795KlH c43795KlH = new C43795KlH(jQx, abstractC40252J6p, interfaceC44158Ks2, interfaceC44159Ks3, bool, function12, function1, c4d0, i);
        KK8 kk8 = (KK8) interfaceC44159Ks3;
        C24750yX.A0G(function1, 0);
        C06E c06e = AbstractC41991JtM.A01;
        Integer numValueOf = Integer.valueOf(kk8.A00);
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        AbstractC41991JtM.A03(numValueOf, "request_resnapshot", awakeTimeSinceBootClock.now());
        MDCoreResnapshotHandler mDCoreResnapshotHandler = kk8.A01.A05;
        boolean z = kk8.A03;
        String str = kk8.A02;
        C36646Hav c36646HavA00 = C36646Hav.A00(function1, c43795KlH, 5);
        C24750yX.A0G(str, 1);
        AbstractC41991JtM.A01(numValueOf, str, "resnapshot_reason");
        AbstractC41991JtM.A02(numValueOf, "request_resnapshot", awakeTimeSinceBootClock.now());
        AtomicBoolean atomicBoolean = mDCoreResnapshotHandler.A04;
        if (atomicBoolean.get() || mDCoreResnapshotHandler.A03.get()) {
            if (mDCoreResnapshotHandler.A03.get()) {
                InterfaceC44802L6g interfaceC44802L6gA00 = JGG.A00().A00(numValueOf);
                if (interfaceC44802L6gA00 != null) {
                    interfaceC44802L6gA00.onEndFlowCancel("existing_resnapshot");
                    return;
                }
                return;
            }
            if (!atomicBoolean.get() || z) {
                return;
            }
        } else if (z) {
            if (mDCoreResnapshotHandler.A04.compareAndSet(false, true)) {
                long jNow = awakeTimeSinceBootClock.now();
                C06E c06e2 = AbstractC41991JtM.A01;
                synchronized (c06e2) {
                    JAA jaa = new JAA();
                    jaa.A03 = "schedule_resnapshot";
                    jaa.A00 = jNow;
                    jaa.A01 = null;
                    jaa.A02 = numValueOf;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c06e2.add(jaa);
                    AbstractC41991JtM.A00();
                }
                AtomicLong atomicLong = mDCoreResnapshotHandler.A05;
                long j2 = atomicLong.get();
                AbstractC42681u7.A02(null, null, new C29048DmA(mDCoreResnapshotHandler, c36646HavA00, numValueOf, null, 6, j2), mDCoreResnapshotHandler.A06, 3);
                if (j2 == 0) {
                    j = 1000;
                } else {
                    j = j2 * 2;
                    if (j > 60000) {
                        j = 60000;
                    }
                }
                atomicLong.set(j);
                return;
            }
            return;
        }
        MDCoreResnapshotHandler.A01(mDCoreResnapshotHandler, numValueOf, c36646HavA00);
    }
}
