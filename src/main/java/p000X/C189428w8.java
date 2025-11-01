package p000X;

import android.util.LruCache;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8w8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189428w8 {
    public static final C189428w8 A00 = new C189428w8();
    public static final LruCache A01 = new LruCache(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);

    @NeverInline
    public final synchronized C51763P0z A00(C9HM c9hm) {
        return (C51763P0z) A01.get(c9hm);
    }

    @NeverInline
    public final synchronized void A01(C9HM c9hm, C51763P0z c51763P0z) {
        A01.put(c9hm, c51763P0z);
    }

    @NeverInline
    public final synchronized boolean A02(C9HM c9hm) {
        return AnonymousClass001.A1S(A01.get(c9hm));
    }
}
