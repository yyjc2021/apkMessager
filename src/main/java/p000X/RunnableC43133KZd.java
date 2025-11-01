package p000X;

import android.content.Context;
import android.util.LruCache;

/* renamed from: X.KZd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43133KZd implements Runnable {
    public static final String __redex_internal_original_name = "FBIconImpl$get$lambda$21$$inlined$tracePoint$2";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ K4Z A01;
    public final /* synthetic */ InterfaceC44424KwS A02;
    public final /* synthetic */ InterfaceC44425KwT A03;
    public final /* synthetic */ InterfaceC44426KwU A04;
    public final /* synthetic */ C41797Jnk A05;
    public final /* synthetic */ C03G A06;

    public RunnableC43133KZd(Context context, K4Z k4z, InterfaceC44424KwS interfaceC44424KwS, InterfaceC44425KwT interfaceC44425KwT, InterfaceC44426KwU interfaceC44426KwU, C41797Jnk c41797Jnk, C03G c03g) {
        this.A05 = c41797Jnk;
        this.A06 = c03g;
        this.A01 = k4z;
        this.A00 = context;
        this.A02 = interfaceC44424KwS;
        this.A04 = interfaceC44426KwU;
        this.A03 = interfaceC44425KwT;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iA00;
        try {
            C41797Jnk c41797Jnk = this.A05;
            AbstractC36438HSt.A1M(c41797Jnk, "fbicon_get_resource_id");
            C03G c03g = this.A06;
            K4Z k4z = this.A01;
            Context context = this.A00;
            InterfaceC44424KwS interfaceC44424KwS = this.A02;
            InterfaceC44426KwU interfaceC44426KwU = this.A04;
            InterfaceC44425KwT interfaceC44425KwT = this.A03;
            int iOrdinal = interfaceC44424KwS.ordinal();
            if (iOrdinal == 0) {
                iA00 = 0;
            } else {
                AbstractC93754aD.A14(context);
                if (C18N.A1X(C1CO.A03(), 72339167812780289L)) {
                    int iA04 = (int) AbstractC066207a.A04(C18N.A0B(C1CO.A03(), 72620642789556269L), 100L, 2000L);
                    LruCache lruCache = k4z.A01;
                    if (lruCache == null) {
                        synchronized (k4z.A07) {
                            lruCache = k4z.A01;
                            if (lruCache == null) {
                                lruCache = new LruCache(iA04);
                                k4z.A01 = lruCache;
                            }
                        }
                    }
                    N2E n2e = new N2E(interfaceC44424KwS, interfaceC44425KwT, interfaceC44426KwU);
                    Object obj = k4z.A07;
                    synchronized (obj) {
                        Integer num = (Integer) lruCache.get(n2e);
                        if (num != null) {
                            iA00 = num.intValue();
                        } else {
                            iA00 = ((C41645Jl1) k4z.A03.get()).A00((iOrdinal << 8) | (interfaceC44424KwS.BDQ().intValue() << 24) | (interfaceC44426KwU.ordinal() << 5) | interfaceC44425KwT.ordinal());
                            synchronized (obj) {
                                lruCache.put(n2e, Integer.valueOf(iA00));
                            }
                        }
                    }
                } else {
                    iA00 = ((C41645Jl1) k4z.A03.get()).A00((iOrdinal << 8) | (interfaceC44424KwS.BDQ().intValue() << 24) | (interfaceC44426KwU.ordinal() << 5) | interfaceC44425KwT.ordinal());
                }
            }
            AbstractC36438HSt.A1K(c41797Jnk, Integer.valueOf(iA00), "fbicon_get_resource_id", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A05, "fbicon_get_resource_id");
            throw th;
        }
    }
}
