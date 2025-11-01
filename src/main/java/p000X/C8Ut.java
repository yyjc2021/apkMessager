package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.8Ut */
/* loaded from: classes5.dex */
public final class C8Ut {
    public final C273418w A00 = C273518x.A00(68228);

    public static final String A00(FbUserSession fbUserSession, C8Ut c8Ut, User user, boolean z) {
        String str = user.A1T;
        if (str == null || str.length() == 0 || !((C469524r) C273418w.A0D(c8Ut.A00)).A03(fbUserSession)) {
            return null;
        }
        String strA00 = AbstractC22999AvA.A00(str);
        return !z ? strA00 : AbstractC10760Rg.A0k(strA00, " \u2022 ", AbstractC93744aC.A0k(AbstractC93754aD.A0E(), 2132020725));
    }

    public final String A01(FbUserSession fbUserSession, User user, boolean z, boolean z2) {
        String str;
        C24750yX.A0G(fbUserSession, 0);
        if (z2 && (str = user.A1S) != null && str.length() != 0) {
            C273418w.A0G(this.A00);
            if (!C469524r.A00()) {
                String strA00 = AbstractC22999AvA.A00(str);
                if (z) {
                    strA00 = AbstractC10760Rg.A0k(strA00, " \u2022 ", AbstractC93744aC.A0k(AbstractC93754aD.A0E(), 2132020725));
                }
                if (strA00 != null) {
                    return strA00;
                }
            }
        }
        return A00(fbUserSession, this, user, z);
    }
}
