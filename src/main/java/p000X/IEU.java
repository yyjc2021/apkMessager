package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class IEU extends AbstractC878046y {
    public static final J7P A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        J7P j7p = new J7P();
        j7p.A00 = fbUserSessionA0A;
        j7p.A02 = AbstractC93754aD.A0Q(114968);
        j7p.A01 = AbstractC29061Hl.A02(fbUserSessionA0A, 114967);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j7p;
    }
}
