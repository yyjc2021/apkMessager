package p000X;

import android.content.Context;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QQM {
    public final synchronized C53670QWa A00() {
        C53670QWa c53670QWa;
        if (!C53670QWa.A03) {
            throw AnonymousClass001.A0T("GrootSessionManager has not been configured yet");
        }
        c53670QWa = C53670QWa.A02;
        if (c53670QWa == null) {
            C24750yX.A0O("grootSessionManager");
            throw C0RU.createAndThrow();
        }
        return c53670QWa;
    }

    public final synchronized void A01(Context context, QXF qxf) {
        if (!C53670QWa.A03) {
            WeakReference weakReferenceA1C = AbstractC93734aB.A1C(context);
            C53670QWa c53670QWa = new C53670QWa();
            c53670QWa.A01 = weakReferenceA1C;
            c53670QWa.A00 = qxf;
            if (!qxf.A08) {
                C53670QWa.A00(c53670QWa);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C53670QWa.A02 = c53670QWa;
            C53670QWa.A03 = true;
        }
    }

    public final synchronized boolean A02() {
        return C53670QWa.A03;
    }
}
