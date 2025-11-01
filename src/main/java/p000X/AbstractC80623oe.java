package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.memorytimeline.maps.ProcMapsMemoryTimelineMetricsSource;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* renamed from: X.3oe */
/* loaded from: classes3.dex */
public abstract class AbstractC80623oe {
    public static final C80833p0 A00() {
        final ProcMapsMemoryTimelineMetricsSource procMapsMemoryTimelineMetricsSource;
        C272118f.A01(114749);
        final C0Js c0Js = (C0Js) C272118f.A01(65750);
        Set setA02 = C272118f.A02(36);
        HandlerThread handlerThreadA02 = ((C1BC) C272118f.A01(16458)).A02("MemoryTimeline", 0);
        handlerThreadA02.start();
        Handler handler = new Handler(handlerThreadA02.getLooper());
        ArrayList arrayList = new ArrayList();
        final CallableC90894Mb callableC90894Mb = new CallableC90894Mb(0);
        final String str = "asl_session_id";
        arrayList.add(new C4ZE(str, callableC90894Mb) { // from class: X.3oh
            public final String A00;
            public final Callable A01;

            {
                this.A00 = str;
                this.A01 = callableC90894Mb;
            }

            @Override // p000X.C4ZE
            public String Av1() {
                return this.A00;
            }

            @Override // p000X.C4ZE
            public String getValue() {
                try {
                    return (String) this.A01.call();
                } catch (Exception unused) {
                    return null;
                }
            }
        });
        final CallableC90894Mb callableC90894Mb2 = new CallableC90894Mb(1);
        final String str2 = "asl_endpoint";
        arrayList.add(new C4ZE(str2, callableC90894Mb2) { // from class: X.3oh
            public final String A00;
            public final Callable A01;

            {
                this.A00 = str2;
                this.A01 = callableC90894Mb2;
            }

            @Override // p000X.C4ZE
            public String Av1() {
                return this.A00;
            }

            @Override // p000X.C4ZE
            public String getValue() {
                try {
                    return (String) this.A01.call();
                } catch (Exception unused) {
                    return null;
                }
            }
        });
        final CallableC90894Mb callableC90894Mb3 = new CallableC90894Mb(2);
        final String str3 = TraceFieldType.IsForeground;
        arrayList.add(new C4ZE(str3, callableC90894Mb3) { // from class: X.3oh
            public final String A00;
            public final Callable A01;

            {
                this.A00 = str3;
                this.A01 = callableC90894Mb3;
            }

            @Override // p000X.C4ZE
            public String Av1() {
                return this.A00;
            }

            @Override // p000X.C4ZE
            public String getValue() {
                try {
                    return (String) this.A01.call();
                } catch (Exception unused) {
                    return null;
                }
            }
        });
        final CallableC80663oi callableC80663oi = new CallableC80663oi();
        final Callable callable = new Callable() { // from class: X.3oj
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                if (AbstractC80643og.A00.nextInt(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) == 0) {
                    return callableC80663oi.call();
                }
                return null;
            }
        };
        final String str4 = "all_thread_names";
        arrayList.add(new C4ZE(str4, callable) { // from class: X.3oh
            public final String A00;
            public final Callable A01;

            {
                this.A00 = str4;
                this.A01 = callable;
            }

            @Override // p000X.C4ZE
            public String Av1() {
                return this.A00;
            }

            @Override // p000X.C4ZE
            public String getValue() {
                try {
                    return (String) this.A01.call();
                } catch (Exception unused) {
                    return null;
                }
            }
        });
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36591931657945377L);
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552));
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310413732675888L);
        HashSet hashSet = new HashSet(setA02);
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552));
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342153422947090742L)) {
            hashSet.add(new InterfaceC24060wq(c0Js) { // from class: X.3oy
                public C14330dQ A00;
                public long A01;
                public final C0Js A02;

                {
                    C24750yX.A0G(c0Js, 1);
                    this.A02 = c0Js;
                }

                @Override // p000X.InterfaceC24060wq
                public Collection getDataPoints() {
                    C14330dQ c14330dQA00 = AbstractC14320dP.A00();
                    if (c14330dQA00 == null) {
                        return C17700kr.A00;
                    }
                    long jNow = this.A02.now();
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C14330dQ c14330dQ = this.A00;
                    if (c14330dQ != null) {
                        C14330dQ c14330dQA002 = c14330dQA00.A00(c14330dQ);
                        Integer num = C0RG.A0Y;
                        AbstractC76803hP.A0W(new C0G0("read_chars", num), arrayListA0t, c14330dQA002.A02);
                        AbstractC76803hP.A0W(new C0G0("write_chars", num), arrayListA0t, c14330dQA002.A05);
                        AbstractC76803hP.A0W(new C0G0("read_bytes", num), arrayListA0t, c14330dQA002.A01);
                        AbstractC76803hP.A0W(new C0G0(AnonymousClass000.A00(269), num), arrayListA0t, c14330dQA002.A04);
                        AbstractC76803hP.A0W(new C0G0("read_syscalls", num), arrayListA0t, c14330dQA002.A03);
                        AbstractC76803hP.A0W(new C0G0("write_syscalls", num), arrayListA0t, c14330dQA002.A06);
                        AbstractC76803hP.A0W(new C0G0(AnonymousClass000.A00(213), num), arrayListA0t, c14330dQA002.A00);
                        AbstractC76803hP.A0W(new C0G0("time_since_last_report", C0RG.A0N), arrayListA0t, jNow - this.A01);
                    }
                    this.A00 = c14330dQA00;
                    this.A01 = jNow;
                    return arrayListA0t;
                }

                @Override // p000X.InterfaceC24060wq
                public /* synthetic */ Map getIndexedDataPoints() {
                    return null;
                }

                @Override // p000X.InterfaceC24060wq
                public boolean shouldCollectMetrics(int i) {
                    return (i & 64) != 0;
                }

                @Override // p000X.InterfaceC24060wq
                public /* synthetic */ boolean supportsIndexedDataPoints() {
                    return false;
                }

                @Override // p000X.InterfaceC24060wq
                public /* synthetic */ boolean shouldCollectMetrics(int i, EnumC10440Pr enumC10440Pr) {
                    return AbstractC10450Ps.A00(enumC10440Pr, this, i);
                }
            });
        }
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552));
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310413733921084L)) {
            ProcMapsMemoryTimelineMetricsSource procMapsMemoryTimelineMetricsSource2 = ProcMapsMemoryTimelineMetricsSource.$redex_init_class;
            procMapsMemoryTimelineMetricsSource = new ProcMapsMemoryTimelineMetricsSource(false, C18N.A1X(AbstractC76803hP.A0B((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552)), 36310413735887170L));
        } else {
            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552));
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310413733855547L)) {
                ProcMapsMemoryTimelineMetricsSource procMapsMemoryTimelineMetricsSource3 = ProcMapsMemoryTimelineMetricsSource.$redex_init_class;
                procMapsMemoryTimelineMetricsSource = new ProcMapsMemoryTimelineMetricsSource(true, C18N.A1X(AbstractC76803hP.A0B((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552)), 36310413735887170L));
            } else {
                procMapsMemoryTimelineMetricsSource = null;
            }
        }
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552));
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310413739295062L)) {
            hashSet.add(new LA1());
        }
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552));
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342153422953185624L)) {
            hashSet.add(new InterfaceC24060wq() { // from class: X.3oz
                public int A00;
                public final Set A01 = new HashSet();

                {
                    synchronized (C0G1.A00) {
                        C0G1.A01.add(this);
                    }
                }

                @Override // p000X.InterfaceC24060wq
                public Collection getDataPoints() {
                    int size;
                    Set set = this.A01;
                    synchronized (set) {
                        size = set.size();
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size2 = this.A00;
                    if (size > size2) {
                        size2 = set.size();
                    }
                    this.A00 = size2;
                    arrayList2.add(new C10460Pt(C0G0.A04, size2, size));
                    return arrayList2;
                }

                @Override // p000X.InterfaceC24060wq
                public /* synthetic */ Map getIndexedDataPoints() {
                    return null;
                }

                @Override // p000X.InterfaceC24060wq
                public boolean shouldCollectMetrics(int i) {
                    return (i & 131072) != 0;
                }

                @Override // p000X.InterfaceC24060wq
                public /* synthetic */ boolean supportsIndexedDataPoints() {
                    return false;
                }

                @Override // p000X.InterfaceC24060wq
                public /* synthetic */ boolean shouldCollectMetrics(int i, EnumC10440Pr enumC10440Pr) {
                    return AbstractC10450Ps.A00(enumC10440Pr, this, i);
                }
            });
        }
        if (procMapsMemoryTimelineMetricsSource != null) {
            hashSet.add(new InterfaceC24060wq(c0Js, procMapsMemoryTimelineMetricsSource) { // from class: X.4Ng
                public long A00;
                public C0Js A01;
                public Collection A02;
                public final InterfaceC24060wq A03;

                {
                    this.A03 = procMapsMemoryTimelineMetricsSource;
                    this.A01 = c0Js;
                }

                @Override // p000X.InterfaceC24060wq
                public synchronized Collection getDataPoints() {
                    if (this.A02 == null || this.A01.now() >= this.A00 + 500) {
                        this.A02 = this.A03.getDataPoints();
                        this.A00 = this.A01.now();
                    }
                    return this.A02;
                }

                @Override // p000X.InterfaceC24060wq
                public /* synthetic */ Map getIndexedDataPoints() {
                    return null;
                }

                @Override // p000X.InterfaceC24060wq
                public boolean shouldCollectMetrics(int i) {
                    return this.A03.shouldCollectMetrics(i);
                }

                @Override // p000X.InterfaceC24060wq
                public /* synthetic */ boolean supportsIndexedDataPoints() {
                    return false;
                }

                public String toString() {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("RateLimited{");
                    sbA0k.append(this.A03);
                    sbA0k.append('}');
                    return sbA0k.toString();
                }

                @Override // p000X.InterfaceC24060wq
                public /* synthetic */ boolean shouldCollectMetrics(int i, EnumC10440Pr enumC10440Pr) {
                    return AbstractC10450Ps.A00(enumC10440Pr, this, i);
                }
            });
        }
        C80833p0 c80833p0 = new C80833p0(handler, c0Js, arrayList, hashSet, iAxI, zAc4);
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A09(null, 65552));
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342153422948729153L)) {
            c80833p0.A0H = true;
        }
        synchronized (C0G2.class) {
            C0G2.A00 = c80833p0;
            List list = C0G2.A01;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0zA c0zA = (C0zA) ((WeakReference) it.next()).get();
                if (c0zA != null) {
                    C0zD.A00(C0G2.A00, c0zA.A00);
                }
            }
            list.clear();
        }
        return c80833p0;
    }

    public static final C80693om A01() {
        C272118f.A01(114749);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return new C80693om(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310413733200179L));
    }
}
