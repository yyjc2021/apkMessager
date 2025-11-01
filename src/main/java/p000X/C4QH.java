package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.4QH */
/* loaded from: classes3.dex */
public abstract class C4QH extends AbstractC878046y {
    public static final C4A1 A00(Object obj) {
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
        C24750yX.A0G(anonymousClass473, 1);
        C4A1 c4a1 = new C4A1();
        c4a1.A01 = AbstractC29061Hl.A02(anonymousClass473, 98566);
        c4a1.A00 = AbstractC29061Hl.A02(anonymousClass473, 98565);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4a1;
    }

    public static final C88914Co A01(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C24750yX.A0G(fbUserSession, 1);
        C88914Co c88914Co = new C88914Co();
        c88914Co.A01 = fbUserSession;
        c88914Co.A05 = C273518x.A00(65687);
        c88914Co.A00 = C18N.A0D();
        c88914Co.A02 = C273318u.A00(68823);
        c88914Co.A03 = C273518x.A00(68933);
        c88914Co.A04 = C273318u.A00(66216);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c88914Co;
    }

    public static final C4HD A02(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C24750yX.A0G(fbUserSession, 1);
        C4HD c4hd = new C4HD();
        c4hd.A04 = fbUserSession;
        c4hd.A07 = C273518x.A00(65687);
        c4hd.A03 = C18N.A0D();
        c4hd.A00 = -1;
        c4hd.A01 = C4HD.A00(c4hd).generateFlowId(98893825, 0);
        C273418w c273418wA00 = C273318u.A00(68823);
        c4hd.A05 = c273418wA00;
        c4hd.A06 = C273518x.A00(68933);
        c4hd.A02 = C18N.A0B(C273418w.A09(c273418wA00), 36597704094060621L) * 1000;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4hd;
    }
}
