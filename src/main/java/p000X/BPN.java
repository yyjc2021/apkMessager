package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class BPN extends AbstractC878046y {
    public static final CSj A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        CSj cSj = new CSj();
        cSj.A00 = fbUserSessionA0A;
        cSj.A01 = AbstractC29061Hl.A02(fbUserSessionA0A, 67460);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cSj;
    }
}
