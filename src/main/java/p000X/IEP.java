package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class IEP extends AbstractC878046y {
    public static final J7G A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        J7G j7g = new J7G();
        j7g.A00 = fbUserSessionA0A;
        C273418w c273418wA00 = C273318u.A00(98361);
        j7g.A01 = c273418wA00;
        j7g.A02 = ((C45611zV) C273418w.A0D(c273418wA00)).A0D(C18N.A0D(), fbUserSessionA0A);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j7g;
    }
}
