package p000X;

import android.os.Handler;
import android.util.Log;
import java.util.WeakHashMap;
import java.util.concurrent.DelayQueue;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NOh {
    public static int A00 = Integer.MAX_VALUE;
    public static volatile InterfaceC55855Rr7 A03;
    public static final Handler A02 = AnonymousClass001.A09();
    public static final int A01 = Math.max((int) (Runtime.getRuntime().availableProcessors() * 1.5f), 3);

    public static InterfaceC55855Rr7 A00() {
        if (A03 == null) {
            synchronized (NOh.class) {
                if (A03 == null) {
                    int i = A01;
                    C48994Nef c48994Nef = new C48994Nef();
                    c48994Nef.A00 = new DelayQueue();
                    c48994Nef.A01 = new OKT[i];
                    int i2 = 0;
                    while (true) {
                        OKT[] oktArr = c48994Nef.A01;
                        if (i2 >= oktArr.length) {
                            break;
                        }
                        oktArr[i2] = new OKT(c48994Nef);
                        c48994Nef.A01[i2].setName(AbstractC10760Rg.A0V("GCD-Thread #", i2));
                        c48994Nef.A01[i2].start();
                        i2++;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A03 = c48994Nef;
                }
            }
        }
        return A03;
    }

    public static synchronized void A01(int i, int i2) {
        if (A03 == null) {
            C48995Neg c48995Neg = new C48995Neg();
            c48995Neg.A00 = new WeakHashMap();
            c48995Neg.A01 = new OLJ(c48995Neg, i, i2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A03 = c48995Neg;
        } else {
            Log.w("GrandCentralDispatch", "GrandCentralDispatch already inited, reinitilazation skipped");
        }
    }

    public static void A02(OGP ogp) {
        int i = A00;
        A00 = i - 1;
        ogp.A00 = i << 32;
        ogp.A02 = null;
        ogp.A01 = 0L;
        A00().A4v(ogp);
    }

    public static void A03(OGP ogp, String str) {
        int i = A00;
        A00 = i - 1;
        ogp.A00 = i << 32;
        ogp.A02 = str;
        ogp.A01 = 0L;
        A00().A4v(ogp);
    }
}
