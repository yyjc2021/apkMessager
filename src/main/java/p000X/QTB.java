package p000X;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public abstract class QTB {
    public static final long A00(Context context, InterfaceC56077RvR interfaceC56077RvR, PfR pfR, QZ6 qz6) throws C52313PkT {
        C24750yX.A0G(qz6, 2);
        C54044Qmv c54044Qmv = qz6.A0C;
        if (c54044Qmv != null) {
            return AbstractC54082QoB.A03(interfaceC56077RvR, pfR, c54044Qmv, qz6.A0E.A2I());
        }
        File file = qz6.A0G;
        if (file == null) {
            throw new C52313PkT("No input data source provided");
        }
        long j = qz6.A06;
        if (j < 0) {
            j = 0;
        }
        long j2 = qz6.A03;
        if (j2 < 0) {
            Uri uriFromFile = Uri.fromFile(file);
            C24750yX.A0C(uriFromFile);
            C53733QZw c53733QZwA03 = AbstractC54083QoE.A03(context, uriFromFile, false);
            if (c53733QZwA03 == null) {
                return -1L;
            }
            j2 = c53733QZwA03.A07;
        }
        return TimeUnit.MILLISECONDS.toMicros(j2 - j);
    }

    public static final void A01(InterfaceC56022RuS interfaceC56022RuS, QZ6 qz6) throws P6G {
        C54044Qmv c54044Qmv = qz6.A0C;
        if (c54044Qmv != null) {
            interfaceC56022RuS.CyD(c54044Qmv);
            return;
        }
        File file = qz6.A0G;
        if (file == null) {
            throw new P6G("No valid data source provided");
        }
        interfaceC56022RuS.CyE(file);
        interfaceC56022RuS.D5o(new C51764P1g(TimeUnit.MILLISECONDS, qz6.A06, qz6.A03));
    }
}
