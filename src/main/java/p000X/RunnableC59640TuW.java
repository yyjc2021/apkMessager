package p000X;

import java.util.List;

/* renamed from: X.TuW, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59640TuW implements Runnable {
    public static final String __redex_internal_original_name = "ConnectivityChange$1";
    public final /* synthetic */ C58439TFm A00;
    public final /* synthetic */ C57274Sk7 A01;

    public RunnableC59640TuW(C58439TFm c58439TFm, C57274Sk7 c57274Sk7) {
        this.A01 = c57274Sk7;
        this.A00 = c58439TFm;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57274Sk7 c57274Sk7 = this.A01;
        synchronized (c57274Sk7.A07) {
            List[] listArr = c57274Sk7.A09;
            int i = c57274Sk7.A00;
            List list = listArr[i];
            List list2 = listArr[1 - i];
            if (list.size() < 10) {
                list.add(this.A00);
            } else {
                c57274Sk7.A00();
                list2.add(this.A00);
                c57274Sk7.A00 = 1 - c57274Sk7.A00;
            }
        }
    }
}
