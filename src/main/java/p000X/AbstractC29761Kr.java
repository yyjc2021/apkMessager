package p000X;

import android.util.Pair;
import com.facebook.fury.context.ReqContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* renamed from: X.1Kr */
/* loaded from: classes2.dex */
public abstract class AbstractC29761Kr implements C4AG {
    public static volatile C29741Kp A07;
    public Map A04;
    public Object A02 = null;
    public Throwable A03 = null;
    public float A00 = 0.0f;
    public boolean A05 = false;
    public Integer A01 = C0RG.A00;
    public final ConcurrentLinkedQueue A06 = new ConcurrentLinkedQueue();

    @NeverInline
    public static C113515Ue A00(Throwable th) {
        C113515Ue c113515Ue = new C113515Ue();
        c113515Ue.A07(th);
        return c113515Ue;
    }

    private void A01() {
        boolean z;
        synchronized (this) {
            z = this.A01 == C0RG.A0C;
        }
        boolean zA02 = A02();
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            AnonymousClass495 anonymousClass495 = (AnonymousClass495) pair.first;
            Executor executor = (Executor) pair.second;
            Runnable runnableC57842iS = new RunnableC57842iS(this, anonymousClass495, z, zA02);
            if (A07 != null) {
                ReqContext reqContextA00 = C03H.A00();
                runnableC57842iS = C0w1.A01(runnableC57842iS, "AbstractDataSource_notifyDataSubscriber", reqContextA00 == null ? 0 : reqContextA00.getType());
            }
            executor.execute(runnableC57842iS);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized boolean A02() {
        boolean z;
        if (isClosed()) {
            z = BXc() ? false : true;
        }
        return z;
    }

    public void A05(float f) {
        synchronized (this) {
            if (this.A05 || this.A01 != C0RG.A00 || f < this.A00) {
                return;
            }
            this.A00 = f;
            Iterator it = this.A06.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                ((Executor) pair.second).execute(new Runnable() { // from class: X.2bt
                    public static final String __redex_internal_original_name = "AbstractDataSource$2";
                    public final /* synthetic */ AnonymousClass495 A01;

                    public RunnableC54532bt(AnonymousClass495 anonymousClass495) {
                        anonymousClass495 = anonymousClass495;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        anonymousClass495.CN0(this.A00);
                    }
                });
            }
        }
    }

    public void A06(Object obj) {
        if (this instanceof C53972al) {
            C2D2.A04((C2D2) obj);
        }
    }

    public void A07(Throwable th) {
        A09(th, null);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:74:0x003b
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public boolean A08(java.lang.Object r5, java.util.Map r6, boolean r7) {
        /*
            r4 = this;
            r4.A04 = r6
            r3 = r4
            r2 = 0
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L3e
            boolean r0 = r4.A05     // Catch: java.lang.Throwable -> L3b
            if (r0 != 0) goto L30
            java.lang.Integer r1 = r4.A01     // Catch: java.lang.Throwable -> L3b
            java.lang.Integer r0 = p000X.C0RG.A00     // Catch: java.lang.Throwable -> L3b
            if (r1 != r0) goto L30
            if (r7 == 0) goto L19
            java.lang.Integer r0 = p000X.C0RG.A01     // Catch: java.lang.Throwable -> L3b
            r4.A01 = r0     // Catch: java.lang.Throwable -> L3b
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.A00 = r0     // Catch: java.lang.Throwable -> L3b
        L19:
            java.lang.Object r1 = r4.A02     // Catch: java.lang.Throwable -> L3b
            if (r1 == r5) goto L24
            r4.A02 = r5     // Catch: java.lang.Throwable -> L21
            r5 = r1
            goto L25
        L21:
            r0 = move-exception
            r2 = r1
            goto L3c
        L24:
            r5 = r2
        L25:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L38
            if (r5 == 0) goto L2b
            r4.A06(r5)
        L2b:
            r0 = 1
            r4.A01()
            return r0
        L30:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L38
            if (r5 == 0) goto L36
            r4.A06(r5)
        L36:
            r0 = 0
            return r0
        L38:
            r0 = move-exception
            r2 = r5
            goto L3c
        L3b:
            r0 = move-exception
        L3c:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3b
            throw r0     // Catch: java.lang.Throwable -> L3e
        L3e:
            r0 = move-exception
            if (r2 == 0) goto L44
            r4.A06(r2)
        L44:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.AbstractC29761Kr.A08(java.lang.Object, java.util.Map, boolean):boolean");
    }

    public boolean A09(Throwable th, Map map) {
        synchronized (this) {
            if (this.A05 || this.A01 != C0RG.A00) {
                return false;
            }
            this.A01 = C0RG.A0C;
            this.A03 = th;
            this.A04 = map;
            A01();
            return true;
        }
    }

    @Override // p000X.C4AG
    public boolean AGF() {
        synchronized (this) {
            if (this.A05) {
                return false;
            }
            this.A05 = true;
            Object obj = this.A02;
            this.A02 = null;
            if (obj != null) {
                A06(obj);
            }
            if (!BXc()) {
                A01();
            }
            synchronized (this) {
                this.A06.clear();
            }
            return true;
        }
    }

    @Override // p000X.C4AG
    public synchronized Throwable Anr() {
        return this.A03;
    }

    @Override // p000X.C4AG
    public synchronized float B7m() {
        return this.A00;
    }

    @Override // p000X.C4AG
    public synchronized Object BAr() {
        return this.A02;
    }

    @Override // p000X.C4AG
    public synchronized boolean BRo() {
        return this.A02 != null;
    }

    @Override // p000X.C4AG
    public synchronized boolean BXc() {
        return this.A01 != C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0030  */
    @Override // p000X.C4AG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DDv(AnonymousClass495 anonymousClass495, Executor executor) {
        boolean z;
        boolean z2;
        C0CO.A02(anonymousClass495);
        C0CO.A02(executor);
        synchronized (this) {
            if (this.A05) {
                return;
            }
            if (this.A01 == C0RG.A00) {
                this.A06.add(Pair.create(anonymousClass495, executor));
            }
            if (BRo() || BXc()) {
                z = true;
            } else {
                z = false;
                if (A02()) {
                }
            }
            if (z) {
                synchronized (this) {
                    z2 = this.A01 == C0RG.A0C;
                }
                Runnable runnableC57842iS = new RunnableC57842iS(this, anonymousClass495, z2, A02());
                if (A07 != null) {
                    ReqContext reqContextA00 = C03H.A00();
                    runnableC57842iS = C0w1.A01(runnableC57842iS, "AbstractDataSource_notifyDataSubscriber", reqContextA00 == null ? 0 : reqContextA00.getType());
                }
                executor.execute(runnableC57842iS);
            }
        }
    }

    @Override // p000X.C4AG
    public synchronized boolean isClosed() {
        return this.A05;
    }
}
