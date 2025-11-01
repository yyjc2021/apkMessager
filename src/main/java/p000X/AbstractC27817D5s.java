package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.D5s, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27817D5s {
    public static final boolean A00(FbUserSession fbUserSession, Long l) {
        return l != null && ((C52712Wn) AbstractC93734aB.A0L(fbUserSession, 67855).get()).A00(0, l.longValue());
    }

    public static final boolean A01(FbUserSession fbUserSession, Long l) {
        return l != null && ((C52712Wn) AbstractC93734aB.A0L(fbUserSession, 67855).get()).A00(32, l.longValue());
    }

    public static final boolean A02(FbUserSession fbUserSession, Long l, Long l2) {
        if (l == null || l2 == null) {
            return false;
        }
        C52712Wn c52712Wn = (C52712Wn) C1C7.A05(fbUserSession, 67855);
        C180498eI c180498eI = (C180498eI) C1C7.A05(fbUserSession, 67826);
        long jLongValue = l.longValue();
        return c52712Wn.A00(33, jLongValue) || c180498eI.A00(jLongValue);
    }
}
