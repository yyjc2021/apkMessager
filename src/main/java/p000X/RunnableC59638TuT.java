package p000X;

import java.util.List;

/* renamed from: X.TuT, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59638TuT implements Runnable {
    public static final String __redex_internal_original_name = "CellIdentity$1";
    public final /* synthetic */ TFx A00;
    public final /* synthetic */ C57278SkC A01;

    public RunnableC59638TuT(TFx tFx, C57278SkC c57278SkC) {
        this.A01 = c57278SkC;
        this.A00 = tFx;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57278SkC c57278SkC = this.A01;
        synchronized (c57278SkC.A09) {
            List[] listArr = c57278SkC.A0B;
            int i = c57278SkC.A00;
            List list = listArr[i];
            List list2 = listArr[1 - i];
            if (list.size() < 10) {
                list.add(this.A00);
            } else {
                c57278SkC.A00();
                list2.add(this.A00);
                c57278SkC.A00 = 1 - c57278SkC.A00;
            }
        }
    }
}
