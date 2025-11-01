package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.5ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C118915ip {
    public int A00;
    public boolean A01;
    public final QuickPerformanceLogger A02;
    public final C118925iq A03;

    public C118915ip() {
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        this.A02 = qPLInstance == null ? QuickPerformanceLoggerProvider.A01 : qPLInstance;
        this.A03 = new C118925iq(5);
    }

    public static final void A00(C118915ip c118915ip, int i) {
        if (c118915ip.A01) {
            QuickPerformanceLogger quickPerformanceLogger = c118915ip.A02;
            quickPerformanceLogger.markerPoint(716778457, "QpSdkReliabilityQpl_clear_points_counter");
            c118915ip.A03.A01();
            quickPerformanceLogger.markerEnd(716778457, i, (short) 2);
            c118915ip.A01 = false;
        }
    }

    public static final void A01(C118915ip c118915ip, ImmutableList immutableList, int i) {
        if (c118915ip.A01) {
            return;
        }
        if (i != c118915ip.A00) {
            c118915ip.A00 = i;
        }
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            c118915ip.A02.markerLinkPivot(716778457, i, AbstractC10760Rg.A0Z("qp_surface_", (String) it.next()));
        }
        c118915ip.A02.markerStart(716778457, i, false);
        c118915ip.A01 = true;
    }
}
