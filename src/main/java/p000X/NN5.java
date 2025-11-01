package p000X;

import com.facebook.location.platform.api.Location;
import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.AbstractMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class NN5 {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public C0M4 A04;
    public C0M4 A05;
    public UserFlowLogger A06;
    public C57412hj A07;
    public Integer A08;
    public Object A09;
    public String A0A;
    public String A0B;
    public ExecutorService A0C;
    public ScheduledExecutorService A0D;
    public AtomicBoolean A0E;
    public AtomicInteger A0F;
    public boolean A0G;

    public static void A00(EnumC46667MKt enumC46667MKt, NN5 nn5, int i) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(nn5.A05), "zero_rated_checkout_session_logging");
        Map mapA00 = C5YT.A00(new Map.Entry[]{new AbstractMap.SimpleEntry("ping_url", nn5.A0A), new AbstractMap.SimpleEntry("ping_id", Integer.toString(i)), new AbstractMap.SimpleEntry("ping_interval", Integer.toString(nn5.A01)), new AbstractMap.SimpleEntry("ping_timeout", Integer.toString(nn5.A02))});
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(enumC46667MKt, "client_event");
            c62112rgA0A.A7f("checkout_session_id", nn5.A0B);
            c62112rgA0A.A6X("timestamp", AnonymousClass002.A06());
            c62112rgA0A.A6Z(Location.EXTRAS, mapA00);
            c62112rgA0A.Beo();
        }
    }

    public static void A01(NN5 nn5) {
        if (nn5.A0D == null) {
            C18960nH.A0E("BalanceDetectionController", "Schedule executor service is null on attempting to fire external ping");
            return;
        }
        C1E6.A0E(new C49917O4c(nn5, nn5.A08.intValue()), C1E6.A08(nn5.A07.A00(nn5.A0A), nn5.A0D, TimeUnit.SECONDS, nn5.A02), nn5.A0C);
        UserFlowLogger userFlowLogger = nn5.A06;
        long jGenerateFlowId = userFlowLogger.generateFlowId(342900598, nn5.A08.intValue());
        C18O.A1I(userFlowLogger, "external_balance_detection", jGenerateFlowId, true);
        A02(nn5, jGenerateFlowId, nn5.A08.intValue());
        A03(nn5, "start", null, nn5.A08.intValue());
        A00(EnumC46667MKt.A03, nn5, nn5.A08.intValue());
        nn5.A08 = Integer.valueOf(nn5.A0F.incrementAndGet());
    }

    public static void A02(NN5 nn5, long j, long j2) {
        UserFlowLogger userFlowLogger = nn5.A06;
        userFlowLogger.flowAnnotate(j, "ping_url", nn5.A0A);
        userFlowLogger.flowAnnotate(j, "ping_id", j2);
        userFlowLogger.flowAnnotate(j, "ping_interval", nn5.A01);
        userFlowLogger.flowAnnotate(j, "ping_timeout", nn5.A02);
    }

    public static void A03(NN5 nn5, String str, String str2, int i) {
        if (nn5.A0E.get()) {
            return;
        }
        PointEditor pointEditorMarkPointWithEditor = nn5.A06.markPointWithEditor(nn5.A03, AbstractC10760Rg.A0Z("ping_", str));
        pointEditorMarkPointWithEditor.addPointData("pingId", i);
        if (str2 != null) {
            pointEditorMarkPointWithEditor.addPointData("result", str2);
        }
        pointEditorMarkPointWithEditor.markerEditingCompleted();
    }
}
