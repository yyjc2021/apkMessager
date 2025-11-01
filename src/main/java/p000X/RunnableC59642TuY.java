package p000X;

import java.util.List;

/* renamed from: X.TuY */
/* loaded from: classes11.dex */
public final class RunnableC59642TuY implements Runnable {
    public static final String __redex_internal_original_name = "QPLEntry$1";
    public final /* synthetic */ C58536TMg A00;
    public final /* synthetic */ C57292Ske A01;

    public RunnableC59642TuY(C58536TMg c58536TMg, C57292Ske c57292Ske) {
        this.A01 = c57292Ske;
        this.A00 = c58536TMg;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57292Ske c57292Ske = this.A01;
        synchronized (c57292Ske.A0E) {
            List[] listArr = c57292Ske.A0G;
            int i = c57292Ske.A00;
            List list = listArr[i];
            List list2 = listArr[1 - i];
            if (list.size() < 1000) {
                list.add(this.A00);
            } else {
                c57292Ske.A00();
                list2.add(this.A00);
                c57292Ske.A00 = 1 - c57292Ske.A00;
            }
        }
    }
}
