package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01903;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ISN extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C39071Ifh A02;

    public ISN() {
        super("SurveyRatingMatrixQuestionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        C39071Ifh c39071Ifh = this.A02;
        C89744Gn c89744Gn = this.A01;
        C26u c26uA0N = AbstractC36440HSv.A0N(c41681s6);
        ImmutableList immutableListA04 = c39071Ifh.A04();
        C26u c26uA0h = AbstractC36436HSr.A0h(c41681s6, null, 0);
        C4GG it = immutableListA04.iterator();
        while (it.hasNext()) {
            JS4 js4A11 = AbstractC36435HSq.A11(it);
            ITL itl = new ITL();
            C38373IIw c38373IIw = new C38373IIw(itl, c41681s6, 0, 0);
            String[] strArr = {"fbUserSession", "question", "questionAnsweredHandler", "responseOption"};
            c38373IIw.A03 = strArr;
            BitSet bitSetA1D = AbstractC93734aB.A1D(4);
            c38373IIw.A02 = bitSetA1D;
            c38373IIw.A01 = itl;
            c38373IIw.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            itl.A00 = fbUserSession;
            bitSetA1D.set(0);
            itl.A03 = js4A11;
            bitSetA1D.set(3);
            itl.A02 = c39071Ifh;
            bitSetA1D.set(1);
            itl.A01 = c89744Gn;
            AbstractC93744aC.A1G(c38373IIw, bitSetA1D, strArr, 2, 4);
            c26uA0h.A2P(c38373IIw.A01);
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2R(C01903.remix_response_divider);
            c49312FhA05.A2T(ImageView.ScaleType.CENTER);
            c49312FhA05.A0K();
            c49312FhA05.A19(2);
            c26uA0h.A2P(c49312FhA05.A2N());
        }
        AbstractC22352AkD.A1G(c26uA0h, c26uA0N);
        return c26uA0N.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A01};
    }
}
