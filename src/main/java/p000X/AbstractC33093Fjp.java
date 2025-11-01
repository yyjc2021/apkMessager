package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;

/* renamed from: X.Fjp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33093Fjp {
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, User user) {
        C18O.A1L(threadKey, 0, fbUserSession);
        if (!ECJ.A1J() && (user == null || !user.A07)) {
            C273418w c273418wA00 = C273518x.A00(147787);
            boolean zA1O = C18P.A1O();
            if ((C18N.A1X(C1CO.A03(), 2378182417530750226L) || !threadKey.A1X()) && user != null && !user.A0E()) {
                c273418wA00.get();
                if (!zA1O) {
                    return true;
                }
            }
        }
        return false;
    }
}
