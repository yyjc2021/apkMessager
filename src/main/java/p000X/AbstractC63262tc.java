package p000X;

import com.facebook.common.network.FbNetworkManager;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2tc */
/* loaded from: classes2.dex */
public abstract class AbstractC63262tc {
    public int A00;
    public String A01;
    public List A02;
    public final C1W7 A03;
    public final QuickPerformanceLogger A04;

    public AbstractC63262tc(QuickPerformanceLogger quickPerformanceLogger) {
        C24750yX.A0G(quickPerformanceLogger, 1);
        this.A04 = quickPerformanceLogger;
        this.A03 = new C1W7(this);
    }

    public static final void A00(AbstractC63262tc abstractC63262tc, String str, String str2, int i) {
        QuickPerformanceLogger quickPerformanceLogger = abstractC63262tc.A04;
        quickPerformanceLogger.markerStart(729361873, i, false);
        quickPerformanceLogger.markerAnnotate(729361873, i, TraceFieldType.HostName, str);
        quickPerformanceLogger.markerAnnotate(729361873, i, "start_network_state", FbNetworkManager.A07(((C1W6) abstractC63262tc).A00.A00));
        quickPerformanceLogger.markerAnnotate(729361873, i, "query_reason", str2);
    }

    public static final void A01(AbstractC63262tc abstractC63262tc, String str, String str2, List list, int i, boolean z) {
        short s;
        QuickPerformanceLogger quickPerformanceLogger = abstractC63262tc.A04;
        quickPerformanceLogger.markerAnnotate(729361873, i, "dialer_resolver_type", str);
        quickPerformanceLogger.markerAnnotate(729361873, i, "secondary_allowed", z);
        if (list == null || list.isEmpty()) {
            quickPerformanceLogger.markerAnnotate(729361873, i, "error_msg", str2);
            s = 3;
        } else {
            quickPerformanceLogger.markerAnnotate(729361873, i, "resolved_ips", C18O.A0j(", ", list, C57202hI.A00));
            quickPerformanceLogger.markerAnnotate(729361873, i, "resolved_ips_count", list.size());
            s = 2;
        }
        quickPerformanceLogger.markerEnd(729361873, i, s);
    }

    public static final void A02(AbstractC63262tc abstractC63262tc, Function0 function0) {
        if (((C1W6) abstractC63262tc).A01) {
            synchronized (abstractC63262tc) {
                function0.invoke();
            }
        }
    }

    public static final void A03(AbstractC63262tc abstractC63262tc, Function0 function0, int i) {
        if (abstractC63262tc.A04.isMarkerOn(729361873, i)) {
            synchronized (abstractC63262tc) {
                function0.invoke();
            }
        }
    }
}
