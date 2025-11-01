package p000X;

import android.os.Handler;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public abstract class QVW {
    public static final Runnable A00;
    public static final Runnable A01;
    public static final C0K4 A06;
    public static final AtomicInteger A05 = AbstractC50863Ofy.A18(0);
    public static final AtomicInteger A04 = AbstractC50863Ofy.A18(0);
    public static final AtomicInteger A03 = AbstractC50863Ofy.A18(0);
    public static final ConcurrentHashMap A02 = AbstractC50863Ofy.A15();

    static {
        C03b c03bA01 = AnonymousClass016.A01(C55273ReY.A00);
        A06 = c03bA01;
        RunnableC51036Oiu runnableC51036Oiu = RunnableC51036Oiu.A00;
        A00 = runnableC51036Oiu;
        RunnableC51168OlP runnableC51168OlP = RunnableC51168OlP.A00;
        A01 = runnableC51168OlP;
        ((Handler) c03bA01.getValue()).post(runnableC51036Oiu);
        ((Handler) A06.getValue()).post(runnableC51168OlP);
    }

    public static final void A00(QHP qhp, int i) {
        int i2 = qhp.A00;
        float f = i2 * 0.5f;
        if (f < 1.0f) {
            f = 1.0f;
        }
        int i3 = (int) f;
        C50906Ogm c50906Ogm = qhp.A01;
        int i4 = c50906Ogm.A02;
        int iA02 = AbstractC066207a.A02(i4 + i, i3, i2);
        if (iA02 == i4 || iA02 == c50906Ogm.A02) {
            return;
        }
        c50906Ogm.A02 = AbstractC066207a.A02(iA02, 1, c50906Ogm.A03);
        C50924Oh6 c50924Oh6A00 = C50906Ogm.A00(c50906Ogm);
        if (c50924Oh6A00 != null) {
            c50924Oh6A00.A02(c50906Ogm.A02);
        }
    }
}
