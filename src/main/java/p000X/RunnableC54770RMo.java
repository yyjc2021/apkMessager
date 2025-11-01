package p000X;

import java.util.List;

/* renamed from: X.RMo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54770RMo implements Runnable {
    public static final String __redex_internal_original_name = "BasicSurfacePipeComponent$3$1";
    public final /* synthetic */ R6V A00;

    public RunnableC54770RMo(R6V r6v) {
        this.A00 = r6v;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (QFS qfs : this.A00.A00.A0R.A00) {
            if (qfs != null) {
                List list = qfs.A00.A01.A00;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    list.get(i);
                }
            }
        }
    }
}
