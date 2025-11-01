package p000X;

import com.facebook.messaging.presencelogging.plugins.logger.mqttlifecycle.PresenceMqttLifeCycleImplementation;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.OBa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50062OBa implements Runnable {
    public static final String __redex_internal_original_name = "MessagingMqttLifeCycleListener$onDisconnectSent$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C49798Nzb A01;

    public RunnableC50062OBa(C49798Nzb c49798Nzb, long j) {
        this.A01 = c49798Nzb;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C46767MOz c46767MOz = this.A01.A01;
        long j = this.A00;
        C48135MuN c48135MuN = c46767MOz.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c48135MuN.A02;
        String strA00 = AbstractC165597oP.A00(666);
        c1ye.A05("messaging.mqtt.lifecycle.MessagingMqttLifeCycleInterfaceSpec", strA00);
        try {
            if (C48135MuN.A00(c48135MuN)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.presencelogging.logger.mqttlifecycle.PresenceMqttLifeCycleImplementation", strA00);
                try {
                    try {
                        PresenceMqttLifeCycleImplementation presenceMqttLifeCycleImplementation = c48135MuN.A03;
                        C58162j1 c58162j1 = (C58162j1) C273418w.A0D(presenceMqttLifeCycleImplementation.A01);
                        C24750yX.A0G(presenceMqttLifeCycleImplementation.A00, 0);
                        C58162j1.A00(c58162j1, null, null, null, C0RG.A01, null, null, Long.valueOf(j), null, false);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
