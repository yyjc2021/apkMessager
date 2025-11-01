package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class AKv implements InterfaceC22206Ahh {
    public C39274Il3 A00;

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AJk(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        C49312Fh c49312FhA05;
        Drawable cg8;
        C49302Fg c49302FgA2N;
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(c41681s6, c1gb);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A2U();
        C6X7 c6x7 = (C6X7) C272118f.A01(65813);
        EnumC113145Sj enumC113145Sj = this.A00.A08;
        AbstractC57693StT abstractC57693StT = AbstractC57693StT.$redex_init_class;
        int iOrdinal = enumC113145Sj.ordinal();
        if (iOrdinal == 10) {
            c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            cg8 = new CG8(c6x7, 0.0f);
        } else {
            if (iOrdinal != 12) {
                c49302FgA2N = null;
                C2GO c2goA0e = AbstractC165607oQ.A0e(c49302FgA2N, c41681s6);
                c2goA0e.A0R();
                c2goA0e.A0Q();
                c26uA00.A2P(c2goA0e.A2N());
                c26uA00.A2P(c1gb);
                c26uA00.A0h(96.0f);
                return c26uA00.A00;
            }
            c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            cg8 = new CG9(c6x7, 0.0f);
        }
        c49312FhA05.A2S(cg8);
        c49302FgA2N = c49312FhA05.A2N();
        C2GO c2goA0e2 = AbstractC165607oQ.A0e(c49302FgA2N, c41681s6);
        c2goA0e2.A0R();
        c2goA0e2.A0Q();
        c26uA00.A2P(c2goA0e2.A2N());
        c26uA00.A2P(c1gb);
        c26uA00.A0h(96.0f);
        return c26uA00.A00;
    }

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AKh(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        C49302Fg c49302FgA2N;
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(c41681s6, c1gb);
        AL6 al6 = (AL6) AbstractC272018e.A05(67285);
        C26u c26uA00 = C26D.A00(c41681s6);
        C39274Il3 c39274Il3 = this.A00;
        AbstractC165647oU.A0v(c39274Il3.A05, c26uA00);
        C26T c26t = c26uA00.A00;
        C26u c26uA002 = C26D.A00(c41681s6);
        C26u c26uA003 = C26D.A00(c41681s6);
        c26uA003.A2U();
        c26uA003.A2S(EnumC49622Gn.FLEX_END);
        c26uA002.A2P(AbstractC165607oQ.A0X(c26uA003, c26t));
        C6X7 c6x7 = (C6X7) C272118f.A01(65813);
        EnumC113145Sj enumC113145Sj = this.A00.A08;
        AbstractC57693StT abstractC57693StT = AbstractC57693StT.$redex_init_class;
        if (enumC113145Sj.ordinal() == 11) {
            Context context = c41681s6.A0C;
            float fA04 = AbstractC165627oS.A04(context);
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2S(new CGC(context, c6x7, fA04));
            c49302FgA2N = c49312FhA05.A2N();
        } else {
            c49302FgA2N = null;
        }
        C2GO c2goA0e = AbstractC165607oQ.A0e(c49302FgA2N, c41681s6);
        c2goA0e.A0R();
        c2goA0e.A0Q();
        c26uA002.A2P(c2goA0e.A2N());
        C26T c26tA0X = AbstractC165607oQ.A0X(c26uA002, c1gb);
        C1GB ls0 = c39274Il3.A08.ordinal() == 9 ? new Ls0(c26tA0X, al6, "AvatarHeart", C17700kr.A00) : c26tA0X;
        C26u c26uA004 = C26D.A00(c41681s6);
        c26uA004.A0y(117.0f);
        c26uA004.A2L(c39274Il3.A0B);
        return new C24895BnA(AbstractC165607oQ.A0X(c26uA004, ls0));
    }

    @Override // p000X.InterfaceC22206Ahh
    public boolean ChK(Context context) {
        return false;
    }

    @Override // p000X.InterfaceC22206Ahh
    public void CwD(View view) {
    }
}
