package p000X;

import android.util.LruCache;

/* renamed from: X.Orr */
/* loaded from: classes10.dex */
public final class C51371Orr extends LruCache {
    public final long A00;
    public final /* synthetic */ C53571QOn A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51371Orr(C53571QOn c53571QOn, int i) {
        super(i);
        this.A01 = c53571QOn;
        C115445br c115445br = c53571QOn.A07.gen;
        long j = c115445br.preload_eviction_duration;
        this.A00 = j;
        if (c115445br.enable_timed_preload_eviction) {
            c53571QOn.A00.postDelayed(new RO4(this), j);
        }
    }

    @Override // android.util.LruCache
    public /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        C52709Ps1 c52709Ps1 = (C52709Ps1) obj2;
        if (!z || c52709Ps1 == null) {
            return;
        }
        C53571QOn c53571QOn = this.A01;
        synchronized (c53571QOn.A08) {
            c53571QOn.A02.A05(c52709Ps1.A07.A08);
        }
    }
}
