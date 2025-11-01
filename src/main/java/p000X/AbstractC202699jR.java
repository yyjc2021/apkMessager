package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.9jR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202699jR {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(FbUserSession fbUserSession, C9GL c9gl) {
        Integer num;
        String strA0m;
        String strA0m2;
        C24750yX.A0G(fbUserSession, 0);
        if (c9gl != null) {
            String str = ((FbUserSessionImpl) fbUserSession).A02;
            HT4 ht4A0J = C18N.A0J(c9gl, C45641Lhb.class, -906014849, -609465631);
            if (ht4A0J == null || (strA0m2 = ht4A0J.A0m()) == null || !strA0m2.equals(str)) {
                HT4 ht4A0J2 = C18N.A0J(c9gl, C9GK.class, 94110131, -498677235);
                num = (ht4A0J2 == null || (strA0m = ht4A0J2.A0m()) == null || !strA0m.equals(str)) ? C0RG.A0C : C0RG.A01;
            } else {
                num = C0RG.A00;
            }
        }
        return num == C0RG.A00;
    }
}
