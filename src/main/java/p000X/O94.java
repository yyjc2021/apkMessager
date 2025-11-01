package p000X;

import android.util.ArrayMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class O94 implements Runnable {
    public static final String __redex_internal_original_name = "VideoPrefetchFb4aMarkerStateHelper$disableLogger$1";
    public final /* synthetic */ C139446fu A00;

    public O94(C139446fu c139446fu) {
        this.A00 = c139446fu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C139446fu c139446fu = this.A00;
        try {
            c139446fu.A01.markerEnd(1906462, (short) 524);
        } catch (IllegalStateException unused) {
        }
        c139446fu.A03.clear();
        Map map = c139446fu.A02;
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            ((ArrayMap) itA0u.next()).clear();
        }
        map.clear();
    }
}
