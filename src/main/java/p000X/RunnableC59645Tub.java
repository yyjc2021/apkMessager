package p000X;

import java.util.List;

/* renamed from: X.Tub, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59645Tub implements Runnable {
    public static final String __redex_internal_original_name = "SignalStrength$1";
    public final /* synthetic */ C58440TFn A00;
    public final /* synthetic */ C57275Sk8 A01;

    public RunnableC59645Tub(C58440TFn c58440TFn, C57275Sk8 c57275Sk8) {
        this.A01 = c57275Sk8;
        this.A00 = c58440TFn;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57275Sk8 c57275Sk8 = this.A01;
        synchronized (c57275Sk8.A07) {
            List[] listArr = c57275Sk8.A09;
            int i = c57275Sk8.A00;
            List list = listArr[i];
            List list2 = listArr[1 - i];
            if (list.size() < 10) {
                list.add(this.A00);
            } else {
                c57275Sk8.A00();
                list2.add(this.A00);
                c57275Sk8.A00 = 1 - c57275Sk8.A00;
            }
        }
    }
}
