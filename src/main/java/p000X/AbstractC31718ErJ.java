package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import redex.C$StoreFenceHelper;

/* renamed from: X.ErJ */
/* loaded from: classes7.dex */
public abstract class AbstractC31718ErJ extends AbstractC878046y {
    public static final C122505pi A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C122505pi c122505pi = new C122505pi();
        c122505pi.A00 = fbUserSessionA0A;
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSessionA0A, 16585);
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        c122505pi.A03 = new C122515pj((C4GJ) c29931LmA0L.get());
        c122505pi.A02 = new C93804aI(970334098);
        c122505pi.A01 = C273318u.A00(82248);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c122505pi;
    }
}
