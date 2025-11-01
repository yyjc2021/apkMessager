package p000X;

import android.app.usage.UsageStatsManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.util.UUID;

/* renamed from: X.3S3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3S3 implements HR8 {
    public static long A00 = -1;
    public static final C3S3 A01 = new C3S3();

    private final long A00(Integer num, String str, String str2) {
        UserFlowLogger userFlowLoggerA0X = C18N.A0X();
        long jGenerateFlowId = C18N.A0X().generateFlowId(111675388, AbstractC066207a.A03(AbstractC08010Dg.A00, new C066307b(1, LocationComponentCompassEngine.SENSOR_DELAY_MICROS)));
        C18O.A1I(userFlowLoggerA0X, "push_to_sync", jGenerateFlowId, false);
        A02(jGenerateFlowId, str);
        userFlowLoggerA0X.flowAnnotateWithCrucialData(jGenerateFlowId, "wapid", str2);
        if (num != null) {
            userFlowLoggerA0X.flowAnnotate(jGenerateFlowId, "mem_state_at_callback", num.intValue());
        }
        userFlowLoggerA0X.flowAnnotate(jGenerateFlowId, "log_and_exit", true);
        userFlowLoggerA0X.flowAnnotateWithCrucialData(jGenerateFlowId, "tszp", (int) Math.min(C18P.A0P().now() - A00, 604800000L));
        return jGenerateFlowId;
    }

    public static final long A01(String str) {
        return C18N.A0X().generateFlowId(111681964, str.hashCode());
    }

    private final void A02(long j, String str) {
        UserFlowLogger userFlowLoggerA0X = C18N.A0X();
        PointEditor pointEditorMarkPointWithEditor = userFlowLoggerA0X.markPointWithEditor(j, str);
        pointEditorMarkPointWithEditor.addPointData(PublicKeyStoreImplKt.KEYS_UPDATE_TIMESTAMP, ((InterfaceC17960lN) C272118f.A01(131160)).now());
        pointEditorMarkPointWithEditor.pointEditingCompleted();
        userFlowLoggerA0X.flowAnnotateWithCrucialData(j, "c", str);
        userFlowLoggerA0X.flowAnnotateWithCrucialData(j, "tszp", (int) Math.min(((InterfaceC17960lN) C272118f.A01(131160)).now() - A00, 604800000L));
    }

    private final void A03(String str, String str2) {
        UserFlowLogger userFlowLoggerA0X = C18N.A0X();
        long jGenerateFlowId = C18N.A0X().generateFlowId(111675388, 0);
        if (userFlowLoggerA0X.isOngoingFlow(jGenerateFlowId)) {
            A02(jGenerateFlowId, str);
        } else {
            C18N.A0X().flowEndSuccess(A00(null, str, str2));
        }
    }

    private final void A04(String str, String str2) {
        UserFlowLogger userFlowLoggerA0X = C18N.A0X();
        long jA01 = A01(str2);
        A02(jA01, str);
        userFlowLoggerA0X.flowAnnotateWithCrucialData(jA01, "wapid", str2);
    }

    @Override // p000X.HR8
    public void C7i(String str, String str2) {
        C18N.A0X().flowEndSuccess(A00(null, "generic_notification_cancelled", str));
        A04("generic_notification_cancelled", str);
        UserFlowLogger userFlowLoggerA0X = C18N.A0X();
        long jA01 = A01(str);
        userFlowLoggerA0X.flowAnnotateWithCrucialData(jA01, "cancel_reason", str2);
        userFlowLoggerA0X.flowEndSuccess(jA01, "cancelling generic notification");
    }

    @Override // p000X.HR8
    public void C7j(String str) {
        A03("generic_notification_rendering", str);
        UserFlowLogger userFlowLoggerA0X = C18N.A0X();
        long jA01 = A01(str);
        if (userFlowLoggerA0X.isOngoingFlow(jA01)) {
            A04("generic_notification_rendering", str);
        } else {
            jA01 = A01(C24750yX.A03(UUID.randomUUID()));
            userFlowLoggerA0X.flowStartIfNotOngoing(jA01, new UserFlowConfig("generic_notification_rendering", false));
            A02(jA01, "generic_notification_rendering");
            userFlowLoggerA0X.flowAnnotateWithCrucialData(jA01, "wapid", str);
            userFlowLoggerA0X.flowAnnotateWithCrucialData(jA01, "unexpected_rendering", 1);
        }
        userFlowLoggerA0X.flowEndSuccess(jA01, "rendering generic notification");
    }

    @Override // p000X.HR8
    public void C7k(String str) {
        A03("generic_notification_scheduled", str);
        A04("generic_notification_scheduled", str);
    }

    @Override // p000X.HR8
    public void C7l(String str, String str2) {
        A03("generic_notification_skip", str);
        A04("generic_notification_skip", str);
        C18N.A0X().flowEndCancel(A01(str), str2, "cancelling generic notification");
    }

    @Override // p000X.HR8
    public void C7m(String str) {
        A03("generic_notification_worker_start", str);
        A04("generic_notification_worker_start", str);
    }

    @Override // p000X.HR8
    public void C8D(String str, int i) {
        C24750yX.A0G(str, 1);
        A04("handle_push_notification_with_configs_callback", str);
        UserFlowLogger userFlowLoggerA0X = C18N.A0X();
        long jGenerateFlowId = C18N.A0X().generateFlowId(111675388, 0);
        if (!userFlowLoggerA0X.isOngoingFlow(jGenerateFlowId)) {
            C18N.A0X().flowEndSuccess(A00(Integer.valueOf(i), "handle_push_notification_with_configs_callback", str));
            return;
        }
        A02(jGenerateFlowId, "handle_push_notification_with_configs_callback");
        userFlowLoggerA0X.flowAnnotate(jGenerateFlowId, "mem_state_at_callback", i);
        if (i != (3 - C0RG.A0N.intValue() != 0 ? 4 : 3)) {
            if (i != (3 - C0RG.A0Y.intValue() != 0 ? 4 : 3)) {
                return;
            }
        }
        userFlowLoggerA0X.flowEndCancel(jGenerateFlowId, "connecting/connected");
    }

    @Override // p000X.HR8
    public void CHu(String str) {
        A03("notification_client_notify_new_message", str);
        A04("notification_client_notify_new_message", str);
    }

    @Override // p000X.HR8
    public void CMX(String str) {
        A03("process_push_payload_started", str);
    }

    @Override // p000X.HR8
    public void Cf4(Integer num, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6) {
        long jA00;
        String reason;
        NetworkInfo.State state;
        String str7 = str3;
        String str8 = str2;
        A00 = C18P.A0P().now();
        UserFlowLogger userFlowLoggerA0X = C18N.A0X();
        long jGenerateFlowId = C18N.A0X().generateFlowId(111675388, 0);
        if (userFlowLoggerA0X.isOngoingFlow(jGenerateFlowId)) {
            jA00 = A00(null, "zero_push_received", str);
        } else {
            C18P.A0v();
            long jA0B = C18N.A0B(C1CO.A03(), 72623752331986397L);
            long j = jA0B > 0 ? jA0B * 1000 : 180000L;
            UserFlowConfig userFlowConfig = new UserFlowConfig("push_to_sync", false);
            userFlowConfig.mTtlMs = j;
            userFlowLoggerA0X.flowStart(jGenerateFlowId, userFlowConfig);
            A02(jGenerateFlowId, "zero_push_received");
            jA00 = jGenerateFlowId;
        }
        UserFlowLogger userFlowLoggerA0X2 = C18N.A0X();
        userFlowLoggerA0X2.flowAnnotateWithCrucialData(jA00, "wapid", str);
        if (str2 == null) {
            str8 = "";
        }
        userFlowLoggerA0X2.flowAnnotate(jA00, "pnid", str8);
        if (str3 == null) {
            str7 = "";
        }
        userFlowLoggerA0X2.flowAnnotate(jA00, AbstractC76793hO.A00(42), str7);
        userFlowLoggerA0X2.flowAnnotate(jA00, AbstractC76793hO.A00(41), String.valueOf(num));
        userFlowLoggerA0X2.flowAnnotate(jA00, "server_push_time", String.valueOf(l));
        userFlowLoggerA0X2.flowAnnotate(jA00, "received_time", String.valueOf(l2));
        userFlowLoggerA0X2.flowAnnotate(jA00, "usecase", str4);
        userFlowLoggerA0X2.flowAnnotate(jA00, "envelope_class", str5);
        userFlowLoggerA0X2.flowAnnotate(jA00, "envelope_type", str6);
        FbNetworkManager fbNetworkManager = (FbNetworkManager) C272118f.A01(65824);
        NetworkInfo networkInfoA0B = fbNetworkManager.A0B(10000L, true);
        userFlowLoggerA0X2.flowAnnotate(jA00, TraceFieldType.NetworkType, networkInfoA0B != null ? networkInfoA0B.getType() : -1);
        userFlowLoggerA0X2.flowAnnotate(jA00, "network_subtype", networkInfoA0B != null ? networkInfoA0B.getSubtype() : -1);
        userFlowLoggerA0X2.flowAnnotate(jA00, "network_state", (networkInfoA0B == null || (state = networkInfoA0B.getState()) == null) ? 5 : state.ordinal());
        userFlowLoggerA0X2.flowAnnotate(jA00, AbstractC93724aA.A00(376), fbNetworkManager.A0T());
        userFlowLoggerA0X2.flowAnnotate(jA00, "is_dozing", fbNetworkManager.A0U());
        userFlowLoggerA0X2.flowAnnotate(jA00, "is_power_saving", fbNetworkManager.A0V());
        if (networkInfoA0B == null || (reason = networkInfoA0B.getReason()) == null) {
            reason = StrictModeDI.empty;
        }
        userFlowLoggerA0X2.flowAnnotate(jA00, "connect_reason", reason);
        userFlowLoggerA0X2.flowAnnotateWithCrucialData(jA00, "time_since_app_start_in_ms", (int) (SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime()));
        if (Build.VERSION.SDK_INT >= 30) {
            Object systemService = C18N.A0D().getSystemService("usagestats");
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
            userFlowLoggerA0X2.flowAnnotateWithCrucialData(jA00, "app_standby_bucket", ((UsageStatsManager) systemService).getAppStandbyBucket());
        }
        if (jGenerateFlowId != jA00) {
            C18N.A0X().flowEndSuccess(jA00);
        }
        userFlowLoggerA0X.flowStartIfNotOngoing(A01(str), new UserFlowConfig("zero_push", false));
        A04("zero_push_received", str);
    }
}
