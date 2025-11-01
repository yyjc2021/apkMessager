package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Pu8 */
/* loaded from: classes10.dex */
public final class C52829Pu8 {
    public Context A00;
    public FbUserSession A01;
    public C53384QEv A02;
    public C53916QiY A03;
    public QF1 A04;

    public final void A00() {
        C53916QiY c53916QiY = this.A03;
        C52528Pov c52528Pov = c53916QiY.A05;
        if (c52528Pov != null) {
            c52528Pov.A01.A03 = null;
        }
        QNB qnb = c53916QiY.A0K;
        if (qnb != null) {
            qnb.A00();
            c53916QiY.A0K = null;
        }
        R2F r2f = c53916QiY.A04;
        if (r2f != null) {
            c53916QiY.A0R = false;
            r2f.pause();
        }
    }

    public final void A01() {
        R2F r2f;
        C53916QiY c53916QiY = this.A03;
        C9CC c9cc = c53916QiY.A06;
        if (c9cc == null || (r2f = c53916QiY.A04) == null) {
            return;
        }
        C8D2 c8d2 = r2f.A02;
        if (c8d2 != null) {
            c8d2.A0b.A04(c9cc);
        }
        c53916QiY.A06 = null;
    }
}
