package p000X;

import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LAT implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerSeenHeadsController$SortingRunnable$2";
    public final /* synthetic */ LAS A00;
    public final /* synthetic */ List A01;

    public LAT(LAS las, List list) {
        this.A00 = las;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        LAS las = this.A00;
        List list = las.A00;
        list.clear();
        int i = 0;
        while (true) {
            List list2 = this.A01;
            if (i >= Math.min(3, list2.size())) {
                return;
            }
            list.add(las.A01.get(((Map.Entry) list2.get(i)).getKey()));
            i++;
        }
    }
}
