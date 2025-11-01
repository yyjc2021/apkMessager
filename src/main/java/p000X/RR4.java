package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class RR4 implements Runnable {
    public static final String __redex_internal_original_name = "PreviewController$2";
    public final /* synthetic */ C53556QNw A00;
    public final /* synthetic */ List A01;

    public RR4(C53556QNw c53556QNw, List list) {
        this.A00 = c53556QNw;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list = this.A01;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((QMc) list.get(i)).A00();
        }
    }
}
