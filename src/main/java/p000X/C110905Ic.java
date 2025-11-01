package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5Ic */
/* loaded from: classes4.dex */
public final class C110905Ic {
    public static final BT1 A08 = new BT1("notification_received", ConstantsKt.CAMERA_ID_FRONT, 7);
    public static final BT1 A09 = new BT1("notification_rendering", "15", 7);
    public long A00;
    public boolean A01;
    public final C273418w A07 = C273518x.A00(65687);
    public final C273418w A03 = C273318u.A00(82985);
    public final C273418w A02 = C273518x.A00(131160);
    public final Object A05 = new Object();
    public final Set A06 = new LinkedHashSet();
    public final C273418w A04 = C273518x.A00(16431);

    public static final long A00(C110905Ic c110905Ic, int i) {
        return A01(c110905Ic).generateFlowId(550451290, i);
    }

    public static final UserFlowLogger A01(C110905Ic c110905Ic) {
        return (UserFlowLogger) c110905Ic.A07.A00.get();
    }

    public static final String A02(PushProperty pushProperty) {
        StringBuilder sb = new StringBuilder();
        sb.append("message id: ");
        sb.append(pushProperty.A0A);
        sb.append(", instance key: ");
        sb.append(Integer.valueOf(pushProperty.A00));
        sb.append(", mi trace id: ");
        sb.append(pushProperty.A0B);
        return sb.toString();
    }

    public static final void A03(C110905Ic c110905Ic, PushProperty pushProperty, long j) {
        String str = pushProperty.A0A;
        if (str != null) {
            A01(c110905Ic).flowAnnotate(j, "mid", str);
        }
        String str2 = pushProperty.A0D;
        if (str2 != null) {
            A01(c110905Ic).flowAnnotate(j, "push_notif_type", str2);
        }
        String str3 = pushProperty.A0C;
        if (str3 != null) {
            A01(c110905Ic).flowAnnotate(j, "notification_id", str3);
        }
        Integer num = pushProperty.A06;
        if (num != null) {
            A01(c110905Ic).flowAnnotate(j, "priority_diff", num.intValue());
        }
        A01(c110905Ic).flowAnnotateWithCrucialData(j, "mtrid_1", String.valueOf(pushProperty.A0B));
    }

    public static final void A04(C110905Ic c110905Ic, PushProperty pushProperty, String str) {
        String str2 = str == null ? "rendered" : "suppressed";
        if (!A06(c110905Ic, pushProperty, str2) || pushProperty == null) {
            return;
        }
        long jA00 = A00(c110905Ic, pushProperty.A00);
        if (!A01(c110905Ic).isOngoingFlow(jA00)) {
            A05(c110905Ic, pushProperty, AbstractC10760Rg.A0Z("notification_", str2));
            return;
        }
        UserFlowLogger userFlowLoggerA01 = A01(c110905Ic);
        BT1 bt1 = A09;
        userFlowLoggerA01.flowMarkPoint(jA00, bt1.A01);
        A01(c110905Ic).flowAnnotateWithCrucialData(jA00, "outcome_time_ms", String.valueOf(C273418w.A00(c110905Ic.A02)));
        A01(c110905Ic).flowAnnotate(jA00, "is_rendered", AnonymousClass001.A1T(str));
        if (str != null) {
            A01(c110905Ic).flowAnnotateWithCrucialData(jA00, AbstractC76793hO.A00(666), str);
        }
        A01(c110905Ic).flowAnnotateWithCrucialData(jA00, "c", bt1.A00);
        A01(c110905Ic).flowEndSuccess(jA00);
    }

    public static final void A05(C110905Ic c110905Ic, PushProperty pushProperty, String str) {
        C18960nH.A0N("OpenMessagingPushPathLogger", "Flow is inactive while trying to log for %s", A02(pushProperty));
        C18P.A0v();
        if (C18N.A1X(C1CO.A08(), 36322130400725590L)) {
            long jA00 = A00(c110905Ic, AbstractC066207a.A03(AbstractC08010Dg.A00, new C066307b(1, LocationComponentCompassEngine.SENSOR_DELAY_MICROS)));
            A01(c110905Ic).flowStart(jA00, new UserFlowConfig("unexpected_inactive_flow", false));
            A01(c110905Ic).flowAnnotate(jA00, "c", str);
            A03(c110905Ic, pushProperty, jA00);
            A01(c110905Ic).flowEndCancel(jA00, "unexpected_inactive_flow");
        }
    }

    public static final boolean A06(C110905Ic c110905Ic, PushProperty pushProperty, String str) {
        if (pushProperty == null) {
            C18960nH.A0E("OpenMessagingPushPathLogger", AbstractC10760Rg.A0Z("Did not log. Null pushProperty for action ", str));
        } else {
            NotificationType notificationType = NotificationType.A6C;
            String str2 = pushProperty.A0D;
            if (!notificationType.A00(str2) && !NotificationType.A6O.A00(str2) && !NotificationType.A6P.A00(str2)) {
                if (pushProperty.A0B != null) {
                    return true;
                }
                C18960nH.A0N("OpenMessagingPushPathLogger", AbstractC10760Rg.A0k("Did not log. Null MI Trace ID for action ", str, ", %s"), A02(pushProperty));
                return false;
            }
            C18960nH.A0N("OpenMessagingPushPathLogger", AbstractC10760Rg.A12("Did not log. Notif type is ", str2, " for action ", str, ", %s"), A02(pushProperty));
            long jA00 = A00(c110905Ic, pushProperty.A00);
            if (A01(c110905Ic).isOngoingFlow(jA00)) {
                A03(c110905Ic, pushProperty, jA00);
                A01(c110905Ic).flowEndCancel(jA00, "unsupported_notif_type", null);
                return false;
            }
        }
        return false;
    }

    public void A07(int i, String str) {
        C24750yX.A0G(str, 1);
        long jA00 = A00(this, i);
        if (A01(this).isOngoingFlow(jA00)) {
            A01(this).flowAnnotate(jA00, "last_debug_checkpoint", str);
        } else {
            C18960nH.A0N("OpenMessagingPushPathLogger", "Flow is inactive when adding debug checkpoint for instance key %d", Integer.valueOf(i));
        }
    }

    public void A08(PushProperty pushProperty, String str) {
        C24750yX.A0G(str, 2);
        if (!A06(this, pushProperty, "dropped") || pushProperty == null) {
            return;
        }
        long jA00 = A00(this, pushProperty.A00);
        if (!A01(this).isOngoingFlow(jA00)) {
            A05(this, pushProperty, "notification_dropped");
            return;
        }
        A03(this, pushProperty, jA00);
        A01(this).flowAnnotate(jA00, "drop_reason", str);
        A01(this).flowEndFail(jA00, str, null);
    }

    public void A09(PushProperty pushProperty, String str) {
        C1BN.A09();
        A04(this, pushProperty, str);
    }

    public void A0A(EnumC110885Ia enumC110885Ia, PushInfraMetaData pushInfraMetaData, int i) {
        Long l;
        C24750yX.A0G(pushInfraMetaData, 1);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322130400594517L)) {
            Long l2 = pushInfraMetaData.A03;
            if ((l2 == null || l2.longValue() != 1) && (l = pushInfraMetaData.A02) != null) {
                long jA00 = A00(this, i);
                long jAxI = ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72623898362119674L);
                UserFlowConfig.UserFlowConfigBuilder userFlowConfigBuilder = new UserFlowConfig.UserFlowConfigBuilder("notification_open_messages", false);
                if (jAxI == -1) {
                    userFlowConfigBuilder.mTtlMs = LocationComponentOptions.STALE_STATE_DELAY_MS;
                }
                A01(this).flowStartIfNotOngoing(jA00, userFlowConfigBuilder.build());
                if (jAxI != -1) {
                    synchronized (this.A05) {
                        this.A00 = C273418w.A00(this.A02);
                        this.A06.add(Integer.valueOf(i));
                        if (!this.A01) {
                            C03G c03g = new C03G();
                            c03g.element = new RunnableC28819DhI(this, c03g, jAxI);
                            ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(this.A04);
                            Object obj = c03g.element;
                            if (obj == null) {
                                C24750yX.A0O(C18M.A00(597));
                                throw C0RU.createAndThrow();
                            }
                            scheduledExecutorServiceA0z.schedule((Runnable) obj, jAxI, TimeUnit.MILLISECONDS);
                            this.A01 = true;
                        }
                    }
                }
                UserFlowLogger userFlowLoggerA01 = A01(this);
                BT1 bt1 = A08;
                userFlowLoggerA01.flowMarkPoint(jA00, bt1.A01);
                A01(this).flowAnnotateWithCrucialData(jA00, "mtrid", String.valueOf(l));
                Long l3 = pushInfraMetaData.A04;
                if (l3 != null) {
                    A01(this).flowAnnotate(jA00, "rid", String.valueOf(l3.longValue()));
                }
                String str = pushInfraMetaData.A0E;
                if (str != null) {
                    A01(this).flowAnnotate(jA00, "push_infra_notif_id", str);
                }
                A01(this).flowAnnotate(jA00, "push_source", enumC110885Ia.toString());
                A01(this).flowAnnotateWithCrucialData(jA00, "start_time_ms", String.valueOf(((InterfaceC17960lN) this.A02.A00.get()).now()));
                A01(this).flowAnnotateWithCrucialData(jA00, "c", bt1.A00);
            }
        }
    }

    public void A0B(String str, int i) {
        Integer numValueOf = Integer.valueOf(i);
        long jA00 = A00(this, i);
        if (!A01(this).isOngoingFlow(jA00)) {
            C18960nH.A0N("OpenMessagingPushPathLogger", "Flow is inactive while trying to fail flow for instance key for %d", numValueOf);
        } else {
            A01(this).flowAnnotate(jA00, "drop_reason", str);
            A01(this).flowEndFail(jA00, str, null);
        }
    }
}
