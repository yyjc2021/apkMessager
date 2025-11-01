package p000X;

import java.util.List;

/* renamed from: X.Tuc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59646Tuc implements Runnable {
    public static final String __redex_internal_original_name = "SocketRead$1";
    public final /* synthetic */ TFs A00;
    public final /* synthetic */ C57277SkA A01;

    public RunnableC59646Tuc(TFs tFs, C57277SkA c57277SkA) {
        this.A01 = c57277SkA;
        this.A00 = tFs;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57277SkA c57277SkA = this.A01;
        synchronized (c57277SkA.A08) {
            List[] listArr = c57277SkA.A0A;
            int i = c57277SkA.A00;
            List list = listArr[i];
            List list2 = listArr[1 - i];
            if (list.size() < 10000) {
                list.add(this.A00);
            } else {
                c57277SkA.A00();
                list2.add(this.A00);
                c57277SkA.A00 = 1 - c57277SkA.A00;
            }
        }
    }
}
