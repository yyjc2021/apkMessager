package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import java.nio.ByteBuffer;
import redex.C$StoreFenceHelper;

/* renamed from: X.QmU */
/* loaded from: classes10.dex */
public abstract class AbstractC54025QmU {
    public static final int[] A00 = {2002, 2000, 1920, 1601, 1600, 1001, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, AppLinksTransportProvider.DATAX_OUTGOING_MTU, 800, 800, 480, 400, 400, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH};

    /* JADX WARN: Removed duplicated region for block: B:82:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(ByteBuffer byteBuffer) {
        int i;
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        C133336Oj c133336Oj = new C133336Oj(bArr);
        c133336Oj.A03(16);
        if (c133336Oj.A03(16) == 65535) {
            c133336Oj.A03(24);
        }
        if (c133336Oj.A03(2) == 3) {
            do {
                c133336Oj.A03(2);
            } while (c133336Oj.A0C());
        }
        int iA03 = c133336Oj.A03(10);
        if (c133336Oj.A0C() && c133336Oj.A03(3) > 0) {
            c133336Oj.A07(2);
        }
        char c = c133336Oj.A0C() ? '\ubb80' : '\uac44';
        int iA032 = c133336Oj.A03(4);
        if (c == '\uac44') {
            i = iA032 == 13 ? A00[iA032] : 0;
        } else if (c == '\ubb80') {
            int[] iArr = A00;
            if (iA032 < 14) {
                i = iArr[iA032];
                int i2 = iA03 % 5;
                if (i2 == 1) {
                    if (iA032 == 3 || iA032 == 8) {
                        i++;
                    }
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4 && (iA032 == 3 || iA032 == 8 || iA032 == 11)) {
                        }
                    }
                } else if (iA032 == 8 || iA032 == 11) {
                }
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return i;
    }

    public static void A01(C133336Oj c133336Oj) throws C152217Ae {
        int iA03 = c133336Oj.A03(6);
        if (iA03 < 2 || iA03 > 42) {
            throw C152217Ae.A01(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", AnonymousClass001.A1Z(iA03)));
        }
        c133336Oj.A07(iA03 * 8);
    }

    public static void A02(C133336Oj c133336Oj, QKS qks) throws C152217Ae {
        int iA03 = c133336Oj.A03(5);
        c133336Oj.A07(2);
        AbstractC50866Og1.A1C(c133336Oj, 5);
        if (iA03 >= 7 && iA03 <= 10) {
            c133336Oj.A05();
        }
        if (c133336Oj.A0C()) {
            int iA032 = c133336Oj.A03(3);
            if (qks.A00 == -1 && iA03 >= 0 && iA03 <= 15 && (iA032 == 0 || iA032 == 1)) {
                qks.A00 = iA03;
            }
            if (c133336Oj.A0C()) {
                A01(c133336Oj);
            }
        }
    }

    public static void A03(C133336Oj c133336Oj, QKS qks) throws C152217Ae {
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
                    qks.A02 = AbstractC50865Og0.A07(c133336Oj, 6);
                }
            }
            c133336Oj.A07(i);
        }
        if (c133336Oj.A0C() && AbstractC50865Og0.A1Z(c133336Oj, 3)) {
            A01(c133336Oj);
        }
    }

    public static void A04(C6OJ c6oj, int i) {
        AbstractC50867Og2.A0s(c6oj, i);
    }
}
