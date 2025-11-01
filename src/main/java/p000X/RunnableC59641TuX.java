package p000X;

import java.util.List;

/* renamed from: X.TuX, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59641TuX implements Runnable {
    public static final String __redex_internal_original_name = "MetaData$1";
    public final /* synthetic */ TG5 A00;
    public final /* synthetic */ C57282SkG A01;

    public RunnableC59641TuX(TG5 tg5, C57282SkG c57282SkG) {
        this.A01 = c57282SkG;
        this.A00 = tg5;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57282SkG c57282SkG = this.A01;
        synchronized (c57282SkG.A0P) {
            List[] listArr = c57282SkG.A0R;
            int i = c57282SkG.A00;
            List list = listArr[i];
            List list2 = listArr[1 - i];
            if (list.size() < 1) {
                list.add(this.A00);
            } else {
                c57282SkG.A00();
                list2.add(this.A00);
                c57282SkG.A00 = 1 - c57282SkG.A00;
            }
        }
    }
}
