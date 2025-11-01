package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class KSR implements Runnable {
    public static final String __redex_internal_original_name = "NTAsyncActionController$5";
    public final /* synthetic */ List A00;

    public KSR(List list) {
        this.A00 = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = 0;
        while (true) {
            List list = this.A00;
            if (i >= list.size()) {
                return;
            }
            ((AbstractC41993JtO) list.get(i)).A06();
            i++;
        }
    }
}
