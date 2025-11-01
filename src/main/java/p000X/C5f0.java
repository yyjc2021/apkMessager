package p000X;

import com.facebook.memory.surfacemetrics.SurfaceLifecycleTracker;
import com.facebook.memorytimeline.MemoryTimeline;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: X.5f0 */
/* loaded from: classes4.dex */
public final class C5f0 implements InterfaceC24070ws {
    public SurfaceLifecycleTracker A00;
    public QuickPerformanceLogger A01;
    public HashMap A02;
    public HashSet A03;

    @Override // p000X.InterfaceC24070ws
    public int BAU() {
        return -1;
    }

    @Override // p000X.InterfaceC24070ws
    public void C3b(C0QZ c0qz) {
    }

    @Override // p000X.InterfaceC24070ws
    public void CHT(MemoryTimeline memoryTimeline, C10470Pv c10470Pv) {
        C3Ce c3Ce;
        HashMap mapA0w;
        SurfaceLifecycleTracker surfaceLifecycleTracker = this.A00;
        synchronized (surfaceLifecycleTracker.A01) {
            c3Ce = surfaceLifecycleTracker.A00;
        }
        if (c3Ce != null) {
            int i = c3Ce.A00;
            HashMap map = this.A02;
            synchronized (map) {
                Integer numValueOf = Integer.valueOf(i);
                mapA0w = (HashMap) map.get(numValueOf);
                if (mapA0w == null) {
                    mapA0w = AnonymousClass001.A0w();
                    map.put(numValueOf, mapA0w);
                }
            }
            synchronized (mapA0w) {
                for (C10460Pt c10460Pt : c10470Pv.A00) {
                    C0G0 c0g0 = c10460Pt.A02;
                    C10460Pt c10460Pt2 = (C10460Pt) mapA0w.get(c0g0);
                    if (c10460Pt2 == null || C10460Pt.A00(c10460Pt, c10460Pt2) == c10460Pt) {
                        mapA0w.put(c0g0, c10460Pt);
                        this.A01.markerAnnotate(21379434, i, AbstractC10760Rg.A12("peak", ":", c0g0.A00(), ":", C0QY.A00(c0g0.A01)), Long.toString(c10460Pt.A00));
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC24070ws
    public boolean DLO() {
        return true;
    }
}
