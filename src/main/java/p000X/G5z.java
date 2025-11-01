package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Future;

/* loaded from: classes7.dex */
public final class G5z {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C32787Fbn A04;
    public C35326Gq8 A05;
    public Future A06;
    public AbstractC63382tr A07;
    public InterfaceC880948m A08;
    public volatile C31760EsA A09;
    public volatile C31760EsA A0A;
    public volatile G65 A0B;
    public volatile boolean A0C;
    public volatile boolean A0D;
    public volatile boolean A0E;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r10v0 X.G5z) */
    public static final synchronized void A00(C31768EsK c31768EsK, G65 g65, G5z g5z, String str, Throwable th) {
        G8Y g8y;
        synchronized (g5z) {
            C273418w.A0G(g5z.A03);
            if (!C18N.A1X(C1CO.A05(g5z.A00), 72342084082278614L) || (g8y = g65.A01) == null || !g8y.A00(str)) {
                GI4 gi4 = (GI4) C273418w.A0D(g5z.A01);
                String message = th.getMessage();
                if (message == null) {
                    message = "unknown failure";
                }
                C24750yX.A0G(str, 1);
                if (gi4.A00 != str.hashCode()) {
                    GI4.A00(gi4);
                } else {
                    C0M4 c0m4 = gi4.A01.A00;
                    C18N.A0W(c0m4).markerAnnotate(282134152, gi4.A00, "fail_reason", message);
                    C18N.A0W(c0m4).markerEnd(282134152, gi4.A00, (short) 3);
                    gi4.A00 = -1;
                }
                g5z.A0D = true;
                g5z.A0C = true;
                C35326Gq8 c35326Gq8 = g5z.A05;
                if (c35326Gq8 != null) {
                    C24750yX.A0G(g65, 1);
                    C35326Gq8.A03(c31768EsK, g65, c35326Gq8, str, th);
                }
            }
        }
    }
}
