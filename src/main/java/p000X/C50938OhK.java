package p000X;

import android.os.Debug;
import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.OhK, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50938OhK extends AbstractC882549g {
    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        C51035Oit c51035Oit = new C51035Oit();
        String runtimeStat = Debug.getRuntimeStat("art.gc.gc-count");
        if (runtimeStat != null) {
            c51035Oit.A01 = Integer.parseInt(runtimeStat);
        }
        if (Debug.getRuntimeStat("art.gc.gc-time") != null) {
            c51035Oit.A03 = Integer.parseInt(r0);
        }
        String runtimeStat2 = Debug.getRuntimeStat("art.gc.blocking-gc-count");
        if (runtimeStat2 != null) {
            c51035Oit.A00 = Integer.parseInt(runtimeStat2);
        }
        if (Debug.getRuntimeStat("art.gc.blocking-gc-time") != null) {
            c51035Oit.A02 = Integer.parseInt(r0);
        }
        return c51035Oit;
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        C51035Oit c51035Oit = (C51035Oit) obj;
        C51035Oit c51035Oit2 = (C51035Oit) obj2;
        if (c51035Oit != null && c51035Oit2 != null) {
            quickEventImpl.B04().A02("gc_count", c51035Oit2.A01 - c51035Oit.A01);
            quickEventImpl.B04().A03("gc_time_ms", c51035Oit2.A03 - c51035Oit.A03);
            quickEventImpl.B04().A02(AnonymousClass000.A00(292), c51035Oit2.A00 - c51035Oit.A00);
            quickEventImpl.B04().A03("blocking_gc_time_ms", c51035Oit2.A02 - c51035Oit.A02);
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "runtime_stats";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 38;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return C51035Oit.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return c31081Rc.A06;
    }
}
