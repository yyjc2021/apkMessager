package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.surface.key.SurfaceKey;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.5NS, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5NS {
    public static final Map A00 = new LinkedHashMap();

    public static final SurfaceKey A00(ThreadKey threadKey) {
        SurfaceKey surfaceKey;
        Map map = A00;
        synchronized (map) {
            surfaceKey = (SurfaceKey) map.remove(threadKey);
            if (surfaceKey == null) {
                surfaceKey = new SurfaceKey(SurfaceKey.A01.incrementAndGet());
            }
        }
        return surfaceKey;
    }

    public static final SurfaceKey A01(ThreadKey threadKey) {
        SurfaceKey surfaceKey;
        Map map = A00;
        synchronized (map) {
            Object surfaceKey2 = map.get(threadKey);
            if (surfaceKey2 == null) {
                surfaceKey2 = new SurfaceKey(SurfaceKey.A01.incrementAndGet());
                map.put(threadKey, surfaceKey2);
            }
            surfaceKey = (SurfaceKey) surfaceKey2;
        }
        return surfaceKey;
    }
}
