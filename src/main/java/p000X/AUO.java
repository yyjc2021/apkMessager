package p000X;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public final class AUO implements Runnable {
    public static final String __redex_internal_original_name = "VideoPerformanceTracking$addVpsTransferEventDelegate$1";
    public final /* synthetic */ C111265Jo A00;
    public final /* synthetic */ InterfaceC164327ly A01;
    public final /* synthetic */ String A02;

    public AUO(C111265Jo c111265Jo, InterfaceC164327ly interfaceC164327ly, String str) {
        this.A00 = c111265Jo;
        this.A02 = str;
        this.A01 = interfaceC164327ly;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C111265Jo c111265Jo = this.A00;
        Map mapA0w = c111265Jo.A09;
        if (mapA0w == null) {
            mapA0w = AnonymousClass001.A0w();
            c111265Jo.A09 = mapA0w;
        }
        String str = this.A02;
        InterfaceC164327ly interfaceC164327ly = this.A01;
        if (!mapA0w.containsKey(str)) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.add(AbstractC93734aB.A1C(interfaceC164327ly));
            mapA0w.put(str, arrayListA0t);
        } else {
            List list = (List) mapA0w.get(str);
            if (list != null) {
                list.add(AbstractC93734aB.A1C(interfaceC164327ly));
            }
        }
    }
}
