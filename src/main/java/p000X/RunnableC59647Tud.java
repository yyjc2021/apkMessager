package p000X;

import java.util.List;

/* renamed from: X.Tud, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59647Tud implements Runnable {
    public static final String __redex_internal_original_name = "SocketWrite$1";
    public final /* synthetic */ TFo A00;
    public final /* synthetic */ C57276Sk9 A01;

    public RunnableC59647Tud(TFo tFo, C57276Sk9 c57276Sk9) {
        this.A01 = c57276Sk9;
        this.A00 = tFo;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57276Sk9 c57276Sk9 = this.A01;
        synchronized (c57276Sk9.A07) {
            List[] listArr = c57276Sk9.A09;
            int i = c57276Sk9.A00;
            List list = listArr[i];
            List list2 = listArr[1 - i];
            if (list.size() < 6000) {
                list.add(this.A00);
            } else {
                c57276Sk9.A00();
                list2.add(this.A00);
                c57276Sk9.A00 = 1 - c57276Sk9.A00;
            }
        }
    }
}
