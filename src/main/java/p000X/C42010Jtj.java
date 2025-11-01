package p000X;

import android.util.SparseArray;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Future;

/* renamed from: X.Jtj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42010Jtj {
    public static final Random A0C = new Random();
    public boolean A04;
    public boolean A05;
    public final LinkedList A0B = C18N.A11();
    public final C0M4 A08 = C271818c.A00(131903);
    public final C0M4 A0A = ECG.A0B();
    public final C0M4 A06 = C271818c.A00(16437);
    public final C0M4 A09 = AbstractC36436HSr.A0X();
    public final C0M4 A07 = C271818c.A00(81950);
    public SparseArray A01 = AbstractC36435HSq.A0f();
    public ArrayList A02 = AnonymousClass001.A0t();
    public int A00 = 0;
    public Future A03 = null;

    public static void A00(C42010Jtj c42010Jtj, L02 l02, String str, int i) {
        C18N.A0V(c42010Jtj.A09).markerPoint(l02.getInt(51, 62717953), i, str);
    }

    public static void A01(C42010Jtj c42010Jtj, L02 l02, String str, int i) {
        int i2 = l02.getInt(51, 62717953);
        C0M4 c0m4 = c42010Jtj.A09;
        C18N.A0V(c0m4).markerAnnotate(i2, i, "reason", str);
        C18N.A0V(c0m4).markerEnd(i2, i, (short) 4);
    }

    public static void A02(C42010Jtj c42010Jtj, L02 l02, Throwable th, int i) {
        int i2 = l02.getInt(51, 62717953);
        C0M4 c0m4 = c42010Jtj.A09;
        C18N.A0V(c0m4).markerAnnotate(i2, i, "reason", th.getMessage());
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U = C18N.A0U(c0m4);
        C24750yX.A0G(lightweightQuickPerformanceLoggerA0U, 0);
        Summary summaryFromException = GraphServicesExceptionMigrationAdapter.getSummaryFromException(th);
        if (summaryFromException != null) {
            if ("cache".equals(summaryFromException.source)) {
                LDN.A01(summaryFromException, lightweightQuickPerformanceLoggerA0U, null, i2, i);
            } else {
                LDN.A00(summaryFromException, lightweightQuickPerformanceLoggerA0U, null, i2, i);
            }
        }
        C18N.A0V(c0m4).markerEnd(i2, i, (short) 3);
    }

    public static void A03(C118825ig c118825ig, List list) {
        if (list.isEmpty()) {
            return;
        }
        AbstractC36435HSq.A0x(c118825ig).A06(c118825ig, new KSR(list));
    }
}
