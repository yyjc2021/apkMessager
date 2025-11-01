package p000X;

import android.util.LruCache;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.6JS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6JS {
    public final C50935OhH A00;
    public final C115415bo A01;
    public final Map A02 = new ConcurrentHashMap();
    public final AtomicReference A04 = new AtomicReference("-1");
    public final AtomicBoolean A03 = new AtomicBoolean(false);
    public final LruCache A05 = new LruCache(200);

    public C6JS(C50935OhH c50935OhH, C115415bo c115415bo) {
        this.A01 = c115415bo;
        this.A00 = c50935OhH;
    }

    public final C50974Ohu A00(C50974Ohu c50974Ohu, String str) {
        if (!this.A01.mEnableSendingEventsBasedOnSessionId) {
            return c50974Ohu;
        }
        Map map = this.A02;
        if (map.containsKey(str)) {
            return (C50974Ohu) map.get(str);
        }
        return null;
    }

    public final void A01() {
        Iterator itA12 = AnonymousClass001.A12(this.A02);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (!AnonymousClass001.A0j(entryA13).equals(this.A04.get())) {
                C50974Ohu c50974Ohu = (C50974Ohu) entryA13.getValue();
                if (c50974Ohu != null) {
                    c50974Ohu.A04();
                }
                itA12.remove();
            }
        }
    }

    public final boolean A02(long j, boolean z) {
        boolean z2;
        LruCache lruCache = this.A05;
        synchronized (lruCache) {
            Long lValueOf = Long.valueOf(j);
            z2 = false;
            if (lruCache.get(lValueOf) == null) {
                z2 = true;
                if (z) {
                    lruCache.put(lValueOf, lValueOf);
                }
            }
        }
        return z2;
    }
}
