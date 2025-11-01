package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.presencelogging.plugins.logger.mqttlifecycle.PresenceMqttLifeCycleImplementation;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.ODa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50114ODa implements Runnable {
    public static final String __redex_internal_original_name = "MessagingMqttLifeCycleListener$onConnectSent$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C49798Nzb A01;
    public final /* synthetic */ C262314h A02;

    public RunnableC50114ODa(C49798Nzb c49798Nzb, C262314h c262314h, long j) {
        this.A01 = c49798Nzb;
        this.A00 = j;
        this.A02 = c262314h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C46767MOz c46767MOz = this.A01.A01;
        long j = this.A00;
        C262314h c262314h = this.A02;
        C48135MuN c48135MuN = c46767MOz.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c48135MuN.A02;
        c1ye.A05("messaging.mqtt.lifecycle.MessagingMqttLifeCycleInterfaceSpec", "onConnect");
        try {
            if (C48135MuN.A00(c48135MuN)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.presencelogging.logger.mqttlifecycle.PresenceMqttLifeCycleImplementation", "onConnect");
                try {
                    try {
                        PresenceMqttLifeCycleImplementation presenceMqttLifeCycleImplementation = c48135MuN.A03;
                        C24750yX.A0G(c262314h, 1);
                        C58162j1 c58162j1 = (C58162j1) C273418w.A0D(presenceMqttLifeCycleImplementation.A01);
                        FbUserSession fbUserSession = presenceMqttLifeCycleImplementation.A00;
                        C262414i c262414i = c262314h.A00;
                        Boolean bool = c262414i.A03;
                        C24750yX.A0B(bool);
                        boolean zBooleanValue = bool.booleanValue();
                        Boolean bool2 = c262414i.A02;
                        C24750yX.A0B(bool2);
                        boolean zBooleanValue2 = bool2.booleanValue();
                        C24750yX.A0G(fbUserSession, 0);
                        C58162j1.A00(c58162j1, Boolean.valueOf(zBooleanValue), Boolean.valueOf(zBooleanValue2), null, C0RG.A00, null, null, Long.valueOf(j), null, false);
                        C18P.A18(c1ye);
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
