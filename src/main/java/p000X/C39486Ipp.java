package p000X;

import android.util.LruCache;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ipp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39486Ipp extends ComponentCallbacks2C42073Jv0 {
    public C39486Ipp() {
        this.A00 = new LruCache(10);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
