package p000X;

import java.util.List;

/* renamed from: X.Tua, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59644Tua implements Runnable {
    public static final String __redex_internal_original_name = "RxTxBytes$1";
    public final /* synthetic */ C58442TFy A00;
    public final /* synthetic */ C57279SkD A01;

    public RunnableC59644Tua(C58442TFy c58442TFy, C57279SkD c57279SkD) {
        this.A01 = c57279SkD;
        this.A00 = c58442TFy;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57279SkD c57279SkD = this.A01;
        synchronized (c57279SkD.A09) {
            List[] listArr = c57279SkD.A0B;
            int i = c57279SkD.A00;
            List list = listArr[i];
            List list2 = listArr[1 - i];
            if (list.size() < 1000) {
                list.add(this.A00);
            } else {
                c57279SkD.A00();
                list2.add(this.A00);
                c57279SkD.A00 = 1 - c57279SkD.A00;
            }
        }
    }
}
