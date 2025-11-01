package p000X;

import android.os.SystemClock;
import java.util.List;

/* renamed from: X.Qlg */
/* loaded from: classes10.dex */
public abstract class AbstractC54007Qlg {
    public static int A00 = -1;
    public static final C8F9 A01 = AbstractC50863Ofy.A0U();

    public static void A00(int i, int i2, Object obj) {
        QKR qkr;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        List list = A01.A00;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            C53995QlD c53995QlD = (C53995QlD) list.get(i3);
            HandlerC51362Ori handlerC51362Ori = c53995QlD.A02;
            C53436QHf c53436QHf = c53995QlD.A00;
            if (c53436QHf == null) {
                c53436QHf = new C53436QHf(c53995QlD);
                c53995QlD.A00 = c53436QHf;
            }
            long jNow = c53436QHf.A00.now();
            int i4 = A00;
            synchronized (QKR.A08) {
                qkr = QKR.A07;
                if (qkr != null) {
                    QKR.A07 = qkr.A00;
                    qkr.A00 = null;
                    QKR.A06--;
                } else {
                    qkr = new QKR();
                    qkr.A00 = null;
                }
                qkr.A04 = c53995QlD;
                qkr.A05 = obj;
                qkr.A02 = jElapsedRealtime;
                qkr.A03 = jNow;
                qkr.A01 = i4;
            }
            handlerC51362Ori.obtainMessage(i, i2, 0, qkr).sendToTarget();
        }
    }

    public static void A01(String str, String str2) {
        A00(0, 0, AbstractC10760Rg.A0k(str, ": ", str2));
    }

    public static void A02(String str, String str2) {
        A00(3, 0, AbstractC10760Rg.A0k(str, ": ", str2));
    }

    public static void A03(String str, String str2) {
        A00(2, 0, AbstractC10760Rg.A0k(str, ": ", str2));
    }
}
