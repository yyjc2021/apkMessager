package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.presencelogging.plugins.logger.mqttlifecycle.PresenceMqttLifeCycleImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.MuN */
/* loaded from: classes9.dex */
public final class C48135MuN {
    public FbUserSession A00;
    public C4H2 A01;
    public C1YE A02;
    public PresenceMqttLifeCycleImplementation A03;
    public Object A04;

    public static boolean A00(C48135MuN c48135MuN) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c48135MuN.A04 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c48135MuN.A02;
            c1ye.A02("messaging.presencelogging.logger.mqttlifecycle.PresenceMqttLifeCycleImplementation");
            try {
                try {
                    C4H2 c4h2 = c48135MuN.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.presencelogging.plugins.logger.PresenceLoggerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46738MNs.A00;
                        if (i2 != i || (bool = AbstractC46738MNs.A01) == null) {
                            if (AbstractC46738MNs.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.presencelogging.logger.PresenceLoggerKillSwitch");
                                try {
                                    try {
                                        AbstractC46738MNs.A01 = C18P.A0b(C1CO.A08(), 2342156412240862358L);
                                        AbstractC46738MNs.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC46738MNs.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c48135MuN.A00;
                        C24750yX.A0G(fbUserSession, 1);
                        PresenceMqttLifeCycleImplementation presenceMqttLifeCycleImplementation = new PresenceMqttLifeCycleImplementation();
                        presenceMqttLifeCycleImplementation.A00 = fbUserSession;
                        presenceMqttLifeCycleImplementation.A01 = C273518x.A00(67398);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c48135MuN.A03 = presenceMqttLifeCycleImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c48135MuN.A04 = obj;
                } catch (Exception e2) {
                    c48135MuN.A04 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c48135MuN.A04 != C1Y5.A03;
    }
}
