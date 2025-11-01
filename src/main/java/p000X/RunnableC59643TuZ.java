package p000X;

import java.util.List;

/* renamed from: X.TuZ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59643TuZ implements Runnable {
    public static final String __redex_internal_original_name = "RequestResponseInfo$1";
    public final /* synthetic */ TG9 A00;
    public final /* synthetic */ C57283SkH A01;

    public RunnableC59643TuZ(TG9 tg9, C57283SkH c57283SkH) {
        this.A01 = c57283SkH;
        this.A00 = tg9;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57283SkH c57283SkH = this.A01;
        synchronized (c57283SkH.A0k) {
            List[] listArr = c57283SkH.A0m;
            int i = c57283SkH.A00;
            List list = listArr[i];
            List list2 = listArr[1 - i];
            if (list.size() < 1615) {
                list.add(this.A00);
            } else {
                c57283SkH.A00();
                list2.add(this.A00);
                c57283SkH.A00 = 1 - c57283SkH.A00;
            }
        }
    }
}
