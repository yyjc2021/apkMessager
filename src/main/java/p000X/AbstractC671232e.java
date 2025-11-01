package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.32e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC671232e extends AbstractC878046y {
    public static final C36851iT A00(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C24750yX.A0G(fbUserSession, 1);
        C36851iT c36851iT = new C36851iT();
        c36851iT.A01 = fbUserSession;
        Context contextA0D = C18N.A0D();
        c36851iT.A00 = contextA0D;
        C273418w c273418wA00 = C27791Ba.A00(contextA0D, 65619);
        c36851iT.A04 = c273418wA00;
        c36851iT.A05 = C273518x.A00(16702);
        c36851iT.A03 = C273518x.A00(65892);
        C1Dq c1DqA00 = C1Dq.A00(C273418w.A0D(c273418wA00));
        c1DqA00.A05(new HTU(c36851iT, 2), "com.facebook.zero.ZERO_RATING_STATE_CHANGED");
        c36851iT.A02 = c1DqA00.A02();
        c36851iT.A07 = C36851iT.A00(c36851iT);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c36851iT;
    }
}
