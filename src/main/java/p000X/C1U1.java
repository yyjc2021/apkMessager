package p000X;

import android.os.Process;
import android.os.SystemClock;
import com.facebook.common.dextricks.stats.ClassLoadingStats;
import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.1U1, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1U1 extends AbstractC882549g {
    public final C1U0 A00;
    public final InterfaceC12750aj A04;
    public final InterfaceC12750aj A05;
    public final AtomicLong A01 = new AtomicLong(-1);
    public final AtomicLong A03 = new AtomicLong(-1);
    public final AtomicLong A02 = new AtomicLong(-1);

    public C1U1(C1U0 c1u0, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2) {
        this.A04 = interfaceC12750aj;
        this.A05 = interfaceC12750aj2;
        this.A00 = c1u0;
    }

    public static ListenableFuture A00(C1U1 c1u1) {
        long j;
        ListenableFuture listenableFuture;
        InterfaceC12750aj interfaceC12750aj = c1u1.A04;
        C1U3 c1u3 = (C1U3) interfaceC12750aj.get();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (c1u3) {
            j = jElapsedRealtime - c1u3.A00;
        }
        if (!(j < 0)) {
            C1U4 c1u4 = new C1U4();
            c1u4.A00 = Process.myTid();
            c1u4.A07 = AbstractC14420dZ.A01(AbstractC10760Rg.A0i("/proc/self/task/", "/stat", Process.myTid()))[2];
            return ((C1U3) interfaceC12750aj.get()).A01(new CallableC62262rw(c1u1, c1u4, 4));
        }
        C1U3 c1u32 = (C1U3) interfaceC12750aj.get();
        synchronized (c1u32) {
            listenableFuture = c1u32.A01;
            if (listenableFuture == null) {
                throw AnonymousClass001.A0O();
            }
        }
        return listenableFuture;
    }

    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        return A00(this);
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(final QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        ListenableFuture listenableFuture = (ListenableFuture) obj;
        ListenableFuture listenableFuture2 = (ListenableFuture) obj2;
        if (listenableFuture == null || listenableFuture2 == null || quickEventImpl.A0C != null) {
            return C1FJ.A01;
        }
        C1U3 c1u3 = (C1U3) this.A04.get();
        return C1E6.A05(listenableFuture, listenableFuture2).A00(new C5Xc(new InterfaceC162737jH() { // from class: X.5Xb
            @Override // p000X.InterfaceC162737jH
            public final void ANK(Object obj3, Object obj4) {
                C14330dQ c14330dQA00;
                Object obj5;
                Object obj6;
                C1U1 c1u1 = this;
                QuickEventImpl quickEventImpl2 = quickEventImpl;
                C1U4 c1u4 = (C1U4) obj3;
                C1U4 c1u42 = (C1U4) obj4;
                quickEventImpl2.B04().A03("ps_flt", c1u42.A05 - c1u4.A05);
                if (c1u4.A00 == c1u42.A00) {
                    quickEventImpl2.B04().A03("th_flt", c1u42.A07 - c1u4.A07);
                }
                if (c1u1.A00 != null && (obj5 = c1u4.A0A) != null && (obj6 = c1u42.A0A) != null) {
                    C1U5 c1u5 = (C1U5) obj5;
                    C1U5 c1u52 = (C1U5) obj6;
                    ClassLoadingStats.SnapshotStats snapshotStats = c1u5.A00;
                    ClassLoadingStats.SnapshotStats snapshotStats2 = c1u52.A00;
                    quickEventImpl2.B04().A02("class_load_attempts", snapshotStats2.A00 - snapshotStats.A00);
                    quickEventImpl2.B04().A02("dex_queries", snapshotStats2.A02 - snapshotStats.A02);
                    quickEventImpl2.B04().A02("class_loads_failed", snapshotStats2.A01 - snapshotStats.A01);
                    quickEventImpl2.B04().A02("locator_assists", snapshotStats2.A04 - snapshotStats.A04);
                    quickEventImpl2.B04().A02("wrong_dfa_guesses", snapshotStats2.A03 - snapshotStats.A03);
                    quickEventImpl2.B04().A02("loaded_libs", c1u52.A01.A00 - c1u5.A01.A00);
                }
                C14330dQ c14330dQ = c1u4.A08;
                if (c14330dQ != null && (c14330dQA00 = AbstractC14320dP.A00()) != null) {
                    C14330dQ c14330dQA002 = c14330dQA00.A00(c14330dQ);
                    quickEventImpl2.B04().A03(C18M.A00(1428), c14330dQA002.A00);
                    quickEventImpl2.B04().A03(C18M.A00(1429), c14330dQA002.A01);
                    quickEventImpl2.B04().A03(C18M.A00(1430), c14330dQA002.A02);
                    quickEventImpl2.B04().A03(C18M.A00(1431), c14330dQA002.A03);
                    quickEventImpl2.B04().A03(C18M.A00(1432), c14330dQA002.A04);
                    quickEventImpl2.B04().A03(C18M.A00(1433), c14330dQA002.A05);
                    quickEventImpl2.B04().A03(C18M.A00(1434), c14330dQA002.A06);
                }
                long j = c1u4.A01;
                long j2 = -1;
                if (j != -1) {
                    long j3 = c1u42.A01;
                    if (j3 != -1) {
                        quickEventImpl2.B04().A03("allocstall", j3 - j);
                    }
                }
                long j4 = c1u4.A03;
                if (j4 != -1) {
                    long j5 = c1u42.A03;
                    if (j5 != -1) {
                        quickEventImpl2.B04().A03("pages_in", j5 - j4);
                    }
                }
                long j6 = c1u4.A04;
                if (j6 != -1) {
                    long j7 = c1u42.A04;
                    if (j7 != -1) {
                        quickEventImpl2.B04().A03("pages_out", j7 - j6);
                    }
                }
                long j8 = c1u4.A02;
                if (j8 != -1) {
                    long j9 = c1u42.A02;
                    if (j9 != -1) {
                        quickEventImpl2.B04().A03("pages_steals", j9 - j8);
                        quickEventImpl2.B04().A03("page_steals_since_cold_start", j9 - c1u1.A01.get());
                        quickEventImpl2.B04().A03("page_steals_since_foreground", c1u42.A02 - c1u1.A02.get());
                    }
                }
                quickEventImpl2.B04().A03("ps_min_flt", c1u42.A06 - c1u4.A06);
                C0EF c0efB04 = quickEventImpl2.B04();
                if (c1u42.A09 != null) {
                    C06o c06o = AbstractC065306n.A00;
                    c06o.A00.block();
                    j2 = c06o.A03.get();
                }
                c0efB04.A03("avail_disk_spc_kb", j2);
            }
        }, listenableFuture, listenableFuture2), c1u3.A02);
    }

    @Override // p000X.C4J1
    public String B84() {
        return "io_stats";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 10;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return Future.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return true;
    }
}
