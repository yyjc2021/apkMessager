package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.Calendar;

/* renamed from: X.5uO */
/* loaded from: classes4.dex */
public final class C124935uO {
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    static {
        C28061Ce c28061CeA06 = AbstractC28041Cc.A0B.A06("unread_reels/");
        A05 = c28061CeA06;
        A04 = c28061CeA06.A06("viewed_timestamp");
    }

    public static final long A00(C124935uO c124935uO) {
        return C18O.A06(C273418w.A0B(c124935uO.A02), C28061Ce.A01.A03(A04, ((FbUserSessionImpl) c124935uO.A00).A00));
    }

    public final boolean A01() {
        C273418w.A0G(this.A03);
        if (!C18N.A1X(C1CO.A03(), 72341792024305356L)) {
            long jA00 = C273418w.A00(this.A01);
            C273418w.A0G(this.A03);
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            long timeInMillis = calendar.getTimeInMillis() + (C18N.A08(C1CO.A03(), 72623267000878417L) * 3600000);
            if (jA00 < timeInMillis) {
                C273418w.A0G(this.A03);
                timeInMillis -= (C18N.A08(C1CO.A03(), 72623267000681806L) + 1) * 86400000;
            }
            if (A00(this) >= timeInMillis) {
                return true;
            }
        } else if (A00(this) != 0) {
            String str = ((FbUserSessionImpl) this.A00).A00;
            C48c c48cA0A = C273418w.A0A(this.A02);
            c48cA0A.CkB(C28061Ce.A01.A03(A04, str), 0L);
            c48cA0A.commit();
        }
        return false;
    }
}
