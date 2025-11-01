package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;

/* renamed from: X.Qk0 */
/* loaded from: classes10.dex */
public abstract class AbstractC53964Qk0 {
    public static final int[] A00 = {2002, 2000, 1920, 1601, 1600, 1001, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, AppLinksTransportProvider.DATAX_OUTGOING_MTU, 800, 800, 480, 400, 400, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH};

    public static void A00(C133336Oj c133336Oj) throws C152217Ae {
        int iA03 = c133336Oj.A03(6);
        if (iA03 < 2 || iA03 > 42) {
            throw C152217Ae.A01(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", AnonymousClass001.A1Z(iA03)));
        }
        c133336Oj.A07(iA03 * 8);
    }

    public static void A01(C133336Oj c133336Oj, QKc qKc) throws C152217Ae {
        int iA03 = c133336Oj.A03(5);
        c133336Oj.A07(2);
        AbstractC50866Og1.A1C(c133336Oj, 5);
        if (iA03 >= 7 && iA03 <= 10) {
            c133336Oj.A05();
        }
        if (c133336Oj.A0C()) {
            int iA032 = c133336Oj.A03(3);
            if (qKc.A00 == -1 && iA03 >= 0 && iA03 <= 15 && (iA032 == 0 || iA032 == 1)) {
                qKc.A00 = iA03;
            }
            if (c133336Oj.A0C()) {
                A00(c133336Oj);
            }
        }
    }

    public static void A02(C133336Oj c133336Oj, QKc qKc) throws C152217Ae {
        int i;
        boolean zA1Z = AbstractC50865Og0.A1Z(c133336Oj, 2);
        int iA03 = c133336Oj.A03(8);
        for (int i2 = 0; i2 < iA03; i2++) {
            if (AbstractC50865Og0.A1Z(c133336Oj, 2)) {
                c133336Oj.A07(5);
            }
            if (zA1Z) {
                i = 24;
            } else {
                i = 4;
                if (c133336Oj.A0C()) {
                    if (!c133336Oj.A0C()) {
                        c133336Oj.A07(4);
                    }
                    qKc.A02 = AbstractC50865Og0.A07(c133336Oj, 6);
                }
            }
            c133336Oj.A07(i);
        }
        if (c133336Oj.A0C() && AbstractC50865Og0.A1Z(c133336Oj, 3)) {
            A00(c133336Oj);
        }
    }
}
