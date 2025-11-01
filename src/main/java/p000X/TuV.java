package p000X;

import java.util.List;

/* loaded from: classes11.dex */
public final class TuV implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionQuality$1";
    public final /* synthetic */ C58430TFb A00;
    public final /* synthetic */ C57273Sk6 A01;

    public TuV(C58430TFb c58430TFb, C57273Sk6 c57273Sk6) {
        this.A01 = c57273Sk6;
        this.A00 = c58430TFb;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57273Sk6 c57273Sk6 = this.A01;
        synchronized (c57273Sk6.A06) {
            List[] listArr = c57273Sk6.A08;
            int i = c57273Sk6.A00;
            List list = listArr[i];
            List list2 = listArr[1 - i];
            if (list.size() < 10) {
                list.add(this.A00);
            } else {
                c57273Sk6.A00();
                list2.add(this.A00);
                c57273Sk6.A00 = 1 - c57273Sk6.A00;
            }
        }
    }
}
