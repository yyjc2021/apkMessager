package p000X;

import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* renamed from: X.Qh4, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53839Qh4 {
    public static final byte[] A01 = {0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] A00 = {0, 0, PublicSuffixDatabase.EXCEPTION_MARKER, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static QIB A00(C6OJ c6oj, InterfaceC56108Rw8 interfaceC56108Rw8, int i) throws C152217Ae {
        while (true) {
            QIB qibA00 = QIB.A00(c6oj, interfaceC56108Rw8);
            int i2 = qibA00.A00;
            if (i2 == i) {
                return qibA00;
            }
            AbstractC116545dq.A04("WavHeaderReader", AbstractC10760Rg.A0V("Ignoring unknown WAV chunk: ", i2));
            long j = qibA00.A01;
            long j2 = j + 8;
            if (j % 2 != 0) {
                j2++;
            }
            if (j2 > 2147483647L) {
                throw C152217Ae.A01(AbstractC10760Rg.A0V("Chunk is too large (~2GB+) to skip; id: ", i2));
            }
            interfaceC56108Rw8.DB5((int) j2);
        }
    }

    public static boolean A01(InterfaceC56108Rw8 interfaceC56108Rw8) {
        C6OJ c6ojA0R = AbstractC50863Ofy.A0R(8);
        int i = QIB.A00(c6ojA0R, interfaceC56108Rw8).A00;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        interfaceC56108Rw8.Cgq(c6ojA0R.A02, 0, 4);
        int iA0C = AbstractC50865Og0.A0C(c6ojA0R, 0);
        if (iA0C == 1463899717) {
            return true;
        }
        AbstractC116545dq.A03("WavHeaderReader", AbstractC10760Rg.A0V("Unsupported form type: ", iA0C));
        return false;
    }
}
