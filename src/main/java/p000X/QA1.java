package p000X;

import java.io.IOException;
import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QA1 {
    public static AbstractC52736PsU A00(byte[] serializedParameters) throws GeneralSecurityException {
        try {
            C51968PQd c51968PQd = (C51968PQd) PPK.A04(C53853QhN.A00(), C51968PQd.DEFAULT_INSTANCE, serializedParameters);
            C54042Qmq c54042Qmq = C54042Qmq.A01;
            C54618REa c54618REaA00 = C54618REa.A00(c51968PQd);
            C53486QJp c53486QJp = (C53486QJp) c54042Qmq.A00.get();
            if (c53486QJp.A02.containsKey(new C53591QQf(c54618REaA00.A01, c54618REaA00.getClass()))) {
                return c54042Qmq.A05(c54618REaA00);
            }
            C51934POv c51934POv = new C51934POv();
            c51934POv.A00 = c54618REaA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c51934POv;
        } catch (IOException e) {
            throw new GeneralSecurityException("Failed to parse proto", e);
        }
    }
}
