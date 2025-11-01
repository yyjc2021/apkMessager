package p000X;

import android.content.Context;
import android.view.GestureDetector;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BcB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24214BcB extends C1H4 {
    public FbUserSession A00;
    public C27444CvD A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA08;
        CharSequence charSequenceA08;
        int i;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29303DqS.A00);
        C41681s6 c41681s6 = c479229a.A06;
        GestureDetector gestureDetector = new GestureDetector(c41681s6.A0C, new DEd(c2jgA00, 3));
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(AbstractC165637oT.A0Q(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A04, C29966E3h.A00(gestureDetector, 22), 2)), C0RG.A00, this.A02.BHB(), 2), C0RG.A01, 1.0f, 1);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        int iA08 = AbstractC165627oS.A08(c2jgA00);
        MigColorScheme migColorScheme = this.A02;
        CAY cayA01 = D9f.A01(AbstractC22359AkK.A0T(), this.A02, false);
        MigColorScheme migColorScheme2 = this.A02;
        if (iA08 == 0) {
            strA08 = AbstractC480029j.A08(c2h4A0V, 2132029109);
            Context contextA09 = AbstractC22353AkE.A09(c2h4A0V);
            i = 0;
            charSequenceA08 = D0T.A01(C18N.A0F(contextA09), new C22580Anz(this, C29671DwQ.A00(this, 0), 10), AbstractC480029j.A08(c2h4A0V, 2132029108), AbstractC480029j.A08(c2h4A0V, 2132029115), "[[setting_link]]");
            C24750yX.A0G(fbUserSession, 1);
        } else {
            strA08 = AbstractC480029j.A08(c2h4A0V, 2132029111);
            charSequenceA08 = AbstractC480029j.A08(c2h4A0V, 2132029110);
            i = 1;
            C24750yX.A0G(fbUserSession, 1);
        }
        C24750yX.A0G(migColorScheme2, 2);
        C24598BiN c24598BiN = new C24598BiN();
        c24598BiN.A02 = fbUserSession;
        c24598BiN.A03 = migColorScheme2;
        c24598BiN.A05 = strA08;
        c24598BiN.A04 = charSequenceA08;
        c24598BiN.A00 = i;
        c24598BiN.A01 = 2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(new C25014Bp5(null, CJ9.A02, null, new BW6(c24598BiN, new BT7(DFG.A00(this, 126), null, AbstractC480029j.A08(c2h4A0V, 2132032970), null), null, cayA01, null, null, null, null, null, null, false, true), migColorScheme, false));
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        AbstractC22364AkP.A18(this.A02, c93934aXA0h, false);
        C28261DSh.A01(c2h4A0V, c93934aXA0h, this, 106);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
