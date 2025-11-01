package p000X;

import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public final class AUP implements Runnable {
    public static final String __redex_internal_original_name = "VideoPerformanceTracking$removeVpsTransferEventDelegate$1";
    public final /* synthetic */ C111265Jo A00;
    public final /* synthetic */ InterfaceC164327ly A01;
    public final /* synthetic */ String A02;

    public AUP(C111265Jo c111265Jo, InterfaceC164327ly interfaceC164327ly, String str) {
        this.A00 = c111265Jo;
        this.A02 = str;
        this.A01 = interfaceC164327ly;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        Map map = this.A00.A09;
        if (map != null) {
            String str = this.A02;
            InterfaceC164327ly interfaceC164327ly = this.A01;
            if (!map.containsKey(str) || (list = (List) map.get(str)) == null) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Reference reference = (Reference) it.next();
                if (reference.get() == null || reference.get() == interfaceC164327ly) {
                    it.remove();
                }
            }
        }
    }
}
