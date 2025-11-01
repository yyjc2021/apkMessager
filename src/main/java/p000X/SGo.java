package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import java.util.LinkedHashSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SGo extends AbstractC878046y {
    public static final C58453TGs A00(Object obj) throws NumberFormatException {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C24750yX.A0G(fbUserSession, 1);
        C58453TGs c58453TGs = new C58453TGs();
        c58453TGs.A01 = fbUserSession;
        c58453TGs.A00 = C18N.A0D();
        c58453TGs.A0K = new LinkedHashSet();
        c58453TGs.A0J = C0RG.A00;
        c58453TGs.A09 = C273518x.A00(68094);
        c58453TGs.A07 = C273518x.A00(67424);
        c58453TGs.A0D = C273518x.A00(115407);
        c58453TGs.A0A = AbstractC93754aD.A0Q(69064);
        c58453TGs.A08 = C18N.A0L();
        c58453TGs.A06 = C273518x.A00(16427);
        c58453TGs.A0F = AbstractC165607oQ.A0J();
        ViewerContext viewerContextA00 = C1CL.A00(fbUserSession);
        c58453TGs.A04 = viewerContextA00;
        C19p c19p = (C19p) C272118f.A01(66011);
        c58453TGs.A03 = c19p;
        C24750yX.A0F(viewerContextA00);
        FbUserSession fbUserSessionA06 = c19p.A06(viewerContextA00);
        c58453TGs.A02 = fbUserSessionA06;
        c58453TGs.A05 = AbstractC29061Hl.A02(fbUserSessionA06, 100856);
        c58453TGs.A0B = AbstractC29061Hl.A02(fbUserSession, 69394);
        c58453TGs.A0C = AbstractC29061Hl.A02(fbUserSession, 16585);
        C4JC c4jcA06 = C1DM.A2S.A06("should_send_request_resnapshot");
        C24750yX.A0C(c4jcA06);
        c58453TGs.A0I = (C28051Cd) c4jcA06;
        c58453TGs.A0E = C273518x.A00(68574);
        c58453TGs.A0H = new C33839Fwh(c58453TGs);
        C273418w.A0G(c58453TGs.A07);
        if (C18P.A1O()) {
            AbstractC45281yp.A00(new C58990TgN(c58453TGs, 1), (C4GJ) C273418w.A0D(c58453TGs.A0C));
            c58453TGs.A02(false);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58453TGs;
    }
}
