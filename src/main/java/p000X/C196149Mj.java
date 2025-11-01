package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Mj */
/* loaded from: classes5.dex */
public final class C196149Mj extends C1H4 {
    public FbUserSession A00;
    public List A01;

    public C196149Mj(FbUserSession fbUserSession, List list) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Integer num;
        float f;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2GK c2gkA05 = C2GI.A05(c41681s6);
        c2gkA05.A0T();
        c2gkA05.A2O(AbstractC165607oQ.A02(EnumC45451zD.A07));
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC93744aC.A1D(c2gkA05, enumC45451zD);
        AbstractC93744aC.A1E(c2gkA05, enumC45451zD);
        List list = this.A01;
        if (list.size() != 2) {
            C18960nH.A0P("CompanionAutoStackLayout", "Component does not have exactly 2 items: '%d'", AnonymousClass001.A1Z(list.size()));
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AnonymousClass271 anonymousClass271A0J = null;
            if (i == 0) {
                C29Y c29y = C29X.A02;
                num = C0RG.A00;
                f = 85.0f;
            } else if (i == 1) {
                C29Y c29y2 = C29X.A02;
                num = C0RG.A00;
                f = 15.0f;
            } else {
                c2gkA05.A2P(anonymousClass271A0J);
            }
            C29X c29xA00 = C61672qw.A00(null, num, f, 0);
            anonymousClass271A0J = AbstractC165617oR.A0J((C1GB) this.A01.get(i), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA00);
            c2gkA05.A2P(anonymousClass271A0J);
        }
        c2gkA05.A0D();
        C2GI c2gi = c2gkA05.A01;
        C24750yX.A0C(c2gi);
        return c2gi;
    }
}
