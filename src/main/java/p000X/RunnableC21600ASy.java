package p000X;

import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.ASy, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21600ASy implements Runnable {
    public static final String __redex_internal_original_name = "VideoPerformanceTracking$logAbrDecisionEvent$1";
    public final /* synthetic */ C111265Jo A00;
    public final /* synthetic */ P5M A01;

    public RunnableC21600ASy(C111265Jo c111265Jo, P5M p5m) {
        this.A00 = c111265Jo;
        this.A01 = p5m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        P5M p5m;
        String str;
        Map map;
        List list;
        C111265Jo c111265Jo = this.A00;
        Map map2 = c111265Jo.A09;
        if (map2 == null || map2.size() <= 0 || (str = (p5m = this.A01).videoId) == null || (map = c111265Jo.A09) == null || !map.containsKey(str) || (list = (List) map.get(p5m.videoId)) == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC164327ly interfaceC164327ly = (InterfaceC164327ly) ((Reference) it.next()).get();
            if (interfaceC164327ly != null) {
                interfaceC164327ly.Cj8(p5m);
            }
        }
    }
}
