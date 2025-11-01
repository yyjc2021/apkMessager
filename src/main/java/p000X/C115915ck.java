package p000X;

import android.net.Uri;
import android.util.LruCache;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.5ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115915ck {
    public final AtomicInteger A00;
    public final AtomicReference A01 = new AtomicReference(new LruCache(10));

    public C115915ck(int i) {
        this.A00 = new AtomicInteger(i * 6);
    }

    public final void A00(Uri uri, String str, byte[] bArr, int i) {
        boolean z;
        Queue queue;
        if (str == null || uri == null || bArr == null) {
            AbstractC103564sq.A01(0, "DashChunkMemoryCache", "Invalid input is given");
            return;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        Uri uriBuild = builderBuildUpon.build();
        AtomicReference atomicReference = this.A01;
        synchronized (atomicReference) {
            LruCache lruCache = (LruCache) atomicReference.get();
            if (lruCache == null) {
                return;
            }
            Object c157187Yr = lruCache.get(str);
            if (c157187Yr == null) {
                c157187Yr = new C157187Yr(this);
                lruCache.put(str, c157187Yr);
            }
            C157187Yr c157187Yr2 = (C157187Yr) c157187Yr;
            synchronized (c157187Yr2) {
                if (uriBuild == null) {
                    AbstractC93734aB.A1Y("Trying to store chunk blob with null uri", "DashChunkMemoryCache", new Object[0]);
                } else {
                    String path = uriBuild.getPath();
                    if (path == null) {
                        AbstractC93734aB.A1Y("Uri path is null", "DashChunkMemoryCache", new Object[0]);
                    } else {
                        if (path.endsWith("init.m4a") || path.endsWith("init.m4v") || path.endsWith("init.m4t")) {
                            z = true;
                            queue = c157187Yr2.A02;
                        } else {
                            z = false;
                            queue = c157187Yr2.A01;
                        }
                        C53743Qa9 c53743Qa9 = new C53743Qa9(uriBuild);
                        HashMap map = c157187Yr2.A00;
                        if (!map.containsKey(c53743Qa9)) {
                            byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
                            C24750yX.A0C(bArrCopyOf);
                            C7Pl c7Pl = new C7Pl();
                            c7Pl.A01 = bArrCopyOf;
                            c7Pl.A00 = uriBuild;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            queue.add(c53743Qa9);
                            map.put(c53743Qa9, c7Pl);
                            if (!z && queue.size() > c157187Yr2.A03.A00.get()) {
                                map.remove((C53743Qa9) queue.remove());
                            }
                        }
                    }
                }
            }
        }
    }

    public final byte[] A01(Uri uri, String str) {
        C7Pl c7Pl;
        if (str == null || uri == null) {
            AbstractC103564sq.A01(0, "DashChunkMemoryCache", "Invalid input is given for getDashChunkData");
        } else {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.clearQuery();
            Uri uriBuild = builderBuildUpon.build();
            AtomicReference atomicReference = this.A01;
            synchronized (atomicReference) {
                LruCache lruCache = (LruCache) atomicReference.get();
                if (lruCache == null) {
                    return null;
                }
                Object obj = lruCache.get(str);
                if (obj != null) {
                    C157187Yr c157187Yr = (C157187Yr) obj;
                    C24750yX.A0F(uriBuild);
                    synchronized (c157187Yr) {
                        C24750yX.A0G(uriBuild, 0);
                        c7Pl = (C7Pl) c157187Yr.A00.get(new C53743Qa9(uriBuild));
                    }
                    if (c7Pl != null) {
                        return c7Pl.A01;
                    }
                }
            }
        }
        return null;
    }
}
