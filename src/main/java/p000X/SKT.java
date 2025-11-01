package p000X;

import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* loaded from: classes11.dex */
public final class SKT extends AbstractC882549g implements Callable {
    public static boolean A01 = true;
    public static final String[] A02 = {"Rss:", "Pss:", "Shared_Clean:", "Shared_Dirty:", "Private_Clean:", "Private_Dirty:", "Anonymous:", "Swap:", "SwapPss:"};
    public static final String[] A03 = {"VmRSS:", "RssAnon:", "VmSwap:"};
    public static final Object A04 = Future.class;
    public final C0M4 A00 = C271918d.A00(65773);

    @NeverInline
    public SKT() {
    }

    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        return ((C1U3) this.A00.get()).A01(this);
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(final QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        return quickEventImpl.A0C != null ? C1FJ.A01 : ((C1U3) this.A00.get()).A00(new InterfaceC162747jI() { // from class: X.Tj3
            @Override // p000X.InterfaceC162747jI
            public final void ANK(Object obj3, Object obj4) {
                QuickEventImpl quickEventImpl2 = quickEventImpl;
                TDI tdi = (TDI) obj3;
                TDI tdi2 = (TDI) obj4;
                if (tdi != null) {
                    quickEventImpl2.B04().A03("pss_at_start", tdi.A03);
                    quickEventImpl2.B04().A03("rss_at_start", tdi.A04);
                    quickEventImpl2.B04().A03("anonymous_rss_at_start", tdi.A00);
                    quickEventImpl2.B04().A03("dirty_pss_at_start", tdi.A01);
                    quickEventImpl2.B04().A03("private_dirty_at_start", tdi.A02);
                }
                if (tdi2 != null) {
                    quickEventImpl2.B04().A03("pss_used", tdi2.A03);
                    quickEventImpl2.B04().A03("rss_used", tdi2.A04);
                    quickEventImpl2.B04().A03("anonymous_rss_used", tdi2.A00);
                    quickEventImpl2.B04().A03("dirty_pss_used", tdi2.A01);
                    quickEventImpl2.B04().A03("private_dirty_used", tdi2.A02);
                }
            }
        }, (ListenableFuture) obj, (ListenableFuture) obj2);
    }

    @Override // p000X.C4J1
    public String B84() {
        return "detailed_memory_stats";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 14;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return Future.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return true;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        TDI tdi = new TDI();
        if (A01) {
            long[] jArr = new long[9];
            if (AbstractC17930lJ.A02("/proc/self/smaps_rollup", jArr, A02)) {
                long j = jArr[5];
                if (j != 0 || jArr[0] != 0) {
                    long j2 = jArr[0];
                    long j3 = jArr[7];
                    tdi.A04 = j2 + j3;
                    tdi.A03 = jArr[1] + jArr[8];
                    tdi.A00 = jArr[6] + j3;
                    long j4 = jArr[2];
                    tdi.A01 = (long) (j + (jArr[3] * ((r0 - (jArr[4] + j)) / (j4 + r8))));
                    tdi.A02 = j;
                    return tdi;
                }
            }
        }
        A01 = false;
        long[] jArr2 = new long[3];
        if (AbstractC17930lJ.A02(AnonymousClass000.A00(90), jArr2, A03)) {
            long j5 = jArr2[0];
            long j6 = jArr2[2];
            tdi.A04 = j5 + j6;
            long j7 = jArr2[1];
            if (j7 != 0) {
                tdi.A00 = j7 + j6;
            }
        }
        return tdi;
    }
}
