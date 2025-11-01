package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class BPX extends AbstractC878046y {
    public static final CVQ A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        CVQ cvq = new CVQ();
        cvq.A00 = fbUserSessionA0A;
        cvq.A02 = AbstractC93754aD.A0Q(115605);
        cvq.A01 = AbstractC29061Hl.A00(C18N.A0D(), fbUserSessionA0A, 16585);
        cvq.A05 = C22388Ako.A00(cvq, 76);
        cvq.A04 = new C9Ss(cvq);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cvq;
    }

    public static final C2XI A01(C45U c45u) {
        return new C2XI(AbstractC93764aE.A0D(c45u));
    }
}
