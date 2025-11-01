package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.As7 */
/* loaded from: classes6.dex */
public final class C22813As7 {
    public static final void A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        String strA0r;
        C56332fO c56332fO = new C56332fO(C18O.A0A(C18P.A0J(fbUserSession), C18M.A00(1048)), 14);
        if (C0JZ.A00(c56332fO)) {
            if (threadKey == null || (strA0r = AbstractC165617oR.A0r(threadKey.A02)) == null) {
                strA0r = "";
            }
            c56332fO.A0C("page_id", strA0r);
            c56332fO.Beo();
        }
    }
}
