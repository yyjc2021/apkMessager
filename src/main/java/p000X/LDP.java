package p000X;

import android.util.LruCache;

/* loaded from: classes9.dex */
public final class LDP extends LruCache implements InterfaceC44373Kvb, ORG {
    @Override // p000X.InterfaceC44373Kvb
    public void Byx() {
        evictAll();
    }

    @Override // android.util.LruCache
    public /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        C4N1 c4n1 = (C4N1) obj2;
        if (z) {
            C84233vo.A05.A07(c4n1);
        }
    }
}
