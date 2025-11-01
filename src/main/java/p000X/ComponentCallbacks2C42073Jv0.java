package p000X;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.util.LruCache;

/* renamed from: X.Jv0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class ComponentCallbacks2C42073Jv0 implements ComponentCallbacks2 {
    public LruCache A00;

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.A00.evictAll();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i >= 10) {
            onLowMemory();
        }
    }
}
