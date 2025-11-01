package p000X;

import java.util.List;

/* renamed from: X.TuU, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59639TuU implements Runnable {
    public static final String __redex_internal_original_name = "CellSignalStrength$1";
    public final /* synthetic */ TG7 A00;
    public final /* synthetic */ C57281SkF A01;

    public RunnableC59639TuU(TG7 tg7, C57281SkF c57281SkF) {
        this.A01 = c57281SkF;
        this.A00 = tg7;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57281SkF c57281SkF = this.A01;
        synchronized (c57281SkF.A0J) {
            List[] listArr = c57281SkF.A0L;
            int i = c57281SkF.A00;
            List list = listArr[i];
            List list2 = listArr[1 - i];
            if (list.size() < 10) {
                list.add(this.A00);
            } else {
                c57281SkF.A00();
                list2.add(this.A00);
                c57281SkF.A00 = 1 - c57281SkF.A00;
            }
        }
    }
}
