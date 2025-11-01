package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.messagingclient.componentslogger.components_loggerMCFBridgejniDispatcher;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;

/* renamed from: X.6pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144956pg implements Function2 {
    public final ThreadKey A03;
    public final C273418w A02 = C273518x.A00(16494);
    public final C273418w A01 = C273518x.A00(68999);
    public final C273418w A00 = C273518x.A00(65750);
    public final C4A5 A04 = C1CO.A03();
    public final AtomicReference A07 = new AtomicReference(null);
    public final ConcurrentHashMap A05 = new ConcurrentHashMap();
    public final AtomicInteger A06 = new AtomicInteger(0);

    public C144956pg(ThreadKey threadKey) {
        this.A03 = threadKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean z;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        if (iIntValue != 0) {
            z = true;
            if (iIntValue == 1) {
                z = false;
            } else if (iIntValue != 2) {
                throw AbstractC10760Rg.A03("Unexpected load more state: ", iIntValue);
            }
        }
        if (z) {
            ((MobileConfigUnsafeContext) this.A04).Bfl(72342169981362532L);
        }
        ThreadKey threadKey = this.A03;
        int iHashCode = threadKey.A0z().hashCode();
        if (!zBooleanValue) {
            iHashCode++;
        }
        C0M4 c0m4 = this.A02.A00;
        if (((QuickPerformanceLogger) c0m4.get()).isMarkerOn(66070073, iHashCode)) {
            MPLTracker.interactionCancel(66070073, iHashCode, C273418w.A01(this.A00), "New load triggered");
        }
        ConcurrentHashMap concurrentHashMap = this.A05;
        Integer numValueOf = Integer.valueOf(iHashCode);
        AtomicReference atomicReference = this.A07;
        Number number = (Number) atomicReference.get();
        concurrentHashMap.put(numValueOf, Integer.valueOf(number != null ? number.intValue() : 0));
        MPLTracker.startInteraction(66070073, iHashCode, ((C0Js) this.A00.A00.get()).now());
        if (((MobileConfigUnsafeContext) this.A04).Ac4(72342169982214508L)) {
            components_loggerMCFBridgejniDispatcher.MCIComponentAttributionLoggerStartNative(66070073, iHashCode, 32832, "MCIQPLTTR");
        }
        if (threadKey.A19() || threadKey.A1S() || threadKey.A16()) {
            MPLTracker.expectQuery(66070073, iHashCode, "thread_view", 1, 0L, 0L);
        }
        if (threadKey.A15() && z) {
            Iterator it = AbstractC16250gj.A1H("eb_restore_message_end", "cutover_insert_historical_message_range_end", "reverb_restore_end").iterator();
            while (it.hasNext()) {
                MPLTracker.expectPoint(66070073, iHashCode, AnonymousClass001.A0h(it), true);
            }
        }
        ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(66070073, iHashCode, "thread_type", ThreadKey.A00(threadKey.A06));
        ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(66070073, iHashCode, "is_load_from_remote", z);
        ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(66070073, iHashCode, "is_load_more_old_message", zBooleanValue);
        Number number2 = (Number) atomicReference.get();
        if (number2 != null) {
            ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(66070073, iHashCode, "num_messages_at_start", number2.intValue());
        }
        ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(66070073, iHashCode, "attempt_count", this.A06.incrementAndGet());
        String str = (String) ((C126865yN) this.A01.A00.get()).A09.get();
        if (str != null) {
            ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(66070073, iHashCode, "thread_view_source", str);
        }
        return C0Es.A00;
    }
}
