package p000X;

import com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushnotificationhandler.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerImplementation;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.4A1 */
/* loaded from: classes3.dex */
public final class C4A1 {
    public C273418w A00;
    public C273418w A01;

    public static final C4HD A00(C4A1 c4a1) {
        return (C4HD) c4a1.A01.A00.get();
    }

    public final void A01(PushInfraMetaData pushInfraMetaData, Boolean bool, Integer num, String str, String str2, String str3, String str4, String str5, String str6, Map map, boolean z) {
        String str7;
        if (A00(this).A02()) {
            A00(this).A03(true);
            C4HD c4hdA00 = A00(this);
            if (C4HD.A00(c4hdA00).isOngoingFlow(c4hdA00.A01)) {
                int i = c4hdA00.A00;
                String strA0V = i > 0 ? AbstractC10760Rg.A0V("atid_", i) : "atid";
                UserFlowLogger userFlowLoggerA00 = C4HD.A00(c4hdA00);
                long j = c4hdA00.A01;
                BT1 bt1 = AbstractC92344Tl.A02;
                userFlowLoggerA00.flowMarkPoint(j, bt1.A01);
                if (c4hdA00.A00 == 0) {
                    C4HD.A00(c4hdA00).flowAnnotateWithCrucialData(j, "atid", str);
                    if (str2 != null) {
                        C4HD.A00(c4hdA00).flowAnnotate(j, "debug_atid", str2);
                    }
                    if (str3 != null) {
                        C4HD.A00(c4hdA00).flowAnnotate(j, "push_source", str3);
                    }
                    if (num != null) {
                        C4HD.A00(c4hdA00).flowAnnotate(j, "priority_diff", String.valueOf(num.intValue()));
                    }
                    C4HD.A00(c4hdA00).flowAnnotate(j, "silent_push", z ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                    if (bool != null) {
                        C4HD.A00(c4hdA00).flowAnnotate(j, "is_background", bool.booleanValue() ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                    }
                    if (str4 != null) {
                        C4HD.A00(c4hdA00).flowAnnotate(j, "thread_id", str4);
                    }
                    if (pushInfraMetaData != null && (str7 = pushInfraMetaData.A0E) != null) {
                        C4HD.A00(c4hdA00).flowAnnotate(j, "push_infra_notif_id", str7, str);
                    }
                    if (str5 != null) {
                        C4HD.A00(c4hdA00).flowAnnotate(j, "wa_push_id", str5, str);
                    }
                    if (str6 != null) {
                        C4HD.A00(c4hdA00).flowAnnotate(j, "use_case", str6, str);
                    }
                    C4HD.A00(c4hdA00).flowAnnotate(j, TraceFieldType.NetworkType, ((C126315ww) C273418w.A0D(c4hdA00.A06)).A01());
                    C4HD.A00(c4hdA00).flowAnnotate(j, "is_connection_slow", ((C126315ww) C273418w.A0D(c4hdA00.A06)).A02());
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        C4HD.A00(c4hdA00).flowAnnotate(j, AnonymousClass001.A0j(entryA13), (String) entryA13.getValue());
                    }
                } else {
                    C4HD.A00(c4hdA00).flowAnnotate(j, strA0V, str);
                }
                C4HD.A00(c4hdA00).flowAnnotateWithCrucialData(j, "c", bt1.A00);
            }
        }
    }

    public final void A02(String str, String str2, boolean z, String str3) {
        if (A00(this).A02()) {
            C4HD c4hdA00 = A00(this);
            if (C4HD.A00(c4hdA00).isOngoingFlow(c4hdA00.A01)) {
                UserFlowLogger userFlowLoggerA00 = C4HD.A00(c4hdA00);
                long j = c4hdA00.A01;
                BT1 bt1 = AbstractC92344Tl.A03;
                userFlowLoggerA00.flowMarkPoint(j, bt1.A01);
                if (c4hdA00.A00 == 0 && !z) {
                    C4HD.A00(c4hdA00).flowAnnotate(j, "suppress_in_app_layer", ConstantsKt.CAMERA_ID_BACK);
                    if (str3 != null) {
                        C4HD.A00(c4hdA00).flowAnnotate(j, "suppress_reason", str3);
                    }
                }
                C4HD.A00(c4hdA00).flowAnnotateWithCrucialData(j, "c", bt1.A00);
                C273418w.A0G(c4hdA00.A05);
                if (C18N.A1X(C1CO.A0A(c4hdA00.A04), 36316229116963788L)) {
                    C4HD.A00(c4hdA00).flowAnnotate(j, "tr", true);
                    C4HD.A01(c4hdA00);
                }
            }
        }
        C88914Co c88914Co = (C88914Co) C273418w.A0D(this.A00);
        C273418w.A0G(c88914Co.A02);
        C1YE c1ye = null;
        if (C18N.A1X(C1CO.A0B(c88914Co.A01, 0), 2342159238329609156L)) {
            C88914Co c88914Co2 = (C88914Co) C273418w.A0D(this.A00);
            C273418w.A0G(c88914Co2.A02);
            try {
                if (C18N.A1X(C1CO.A0B(c88914Co2.A01, 0), 36316229117553617L)) {
                    if (str2 == null) {
                        ((C0NX) C273418w.A0D(c88914Co2.A04)).ACl("offline_thread_id_is_null", 561978283).report();
                        return;
                    }
                    C57342hY c57342hY = C57322hW.A00(c88914Co2.A00, c88914Co2.A01).A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    c1ye = c57342hY.A02;
                    c1ye.A05(C18M.A00(95), "logNotificationRendering");
                    if (C57342hY.A00(c57342hY)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04(C18M.A00(96), "logNotificationRendering");
                        try {
                            try {
                                SecureMessageOverWAPushNotificationHandlerImplementation.A02(new C22939AuB(c57342hY.A00, str3, str2, 5));
                            } catch (Exception e) {
                                throw e;
                            }
                        } finally {
                            C18P.A18(c1ye);
                        }
                    }
                } else {
                    if (str == null) {
                        return;
                    }
                    try {
                        long j2 = Long.parseLong(str);
                        if (!((UserFlowLogger) C273418w.A0D(c88914Co2.A05)).isOngoingFlow(j2)) {
                            return;
                        }
                        if (Long.valueOf(j2) == null) {
                            return;
                        }
                        UserFlowLogger userFlowLogger = (UserFlowLogger) C273418w.A0D(c88914Co2.A05);
                        BT1 bt12 = AbstractC92344Tl.A03;
                        userFlowLogger.flowMarkPoint(j2, bt12.A01);
                        if (!z) {
                            ((UserFlowLogger) C273418w.A0D(c88914Co2.A05)).flowAnnotate(j2, "suppress_in_app_layer", ConstantsKt.CAMERA_ID_BACK);
                            if (str3 != null) {
                                ((UserFlowLogger) C273418w.A0D(c88914Co2.A05)).flowAnnotate(j2, "suppress_reason", str3);
                            }
                        }
                        ((UserFlowLogger) C273418w.A0D(c88914Co2.A05)).flowAnnotateWithCrucialData(j2, "c", bt12.A00);
                        ((UserFlowLogger) C273418w.A0D(c88914Co2.A05)).flowEndSuccess(j2, str);
                        C57342hY c57342hY2 = C57322hW.A00(c88914Co2.A00, c88914Co2.A01).A00.A00;
                        AtomicInteger atomicIntegerA152 = C18N.A15();
                        c1ye = c57342hY2.A02;
                        c1ye.A05(C18M.A00(95), "cleanupMessageE2ETraceLog");
                        if (C57342hY.A00(c57342hY2)) {
                            atomicIntegerA152.getAndIncrement();
                            c1ye.A04(C18M.A00(96), "cleanupMessageE2ETraceLog");
                            try {
                                try {
                                    SecureMessageOverWAPushNotificationHandlerImplementation.A02(new C22410AlA(str, c57342hY2.A00, 34));
                                    C18P.A18(c1ye);
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            } catch (Throwable th) {
                                C18P.A18(c1ye);
                                throw th;
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
    }
}
