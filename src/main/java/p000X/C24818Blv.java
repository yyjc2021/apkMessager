package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.presentation.models.NoteUserProfileStyle;
import com.facebook.user.model.UserKey;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Blv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24818Blv extends C1H4 {
    public FbUserSession A00;
    public EnumC34131dQ A01;
    public C53292Zf A02;
    public MigColorScheme A03;
    public NoteTypeEnum A04;
    public BS3 A05;
    public NoteUserProfileStyle A06;
    public UserKey A07;
    public String A08;
    public Function0 A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA2N;
        List list;
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(68418);
        boolean zA1X = C18N.A1X(C1CO.A0A(this.A00), 36320077410877438L);
        C45441zC c45441zCA0J = AbstractC22355AkG.A0J(c479229a, zA1X ? 0.0f : 1.0f);
        C2JI.A00(c479229a, new C36642Har(4, C5EN.A00(c479229a, C29534DuD.A00), c45441zCA0J, this, zA1X), new Object[]{this.A07});
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0O = AbstractC22359AkK.A0O(c45441zCA0J, AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1)), num);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s62);
        FbUserSession fbUserSession = this.A00;
        c53402ZqA05.A2P(fbUserSession);
        c53402ZqA05.A2S(this.A07);
        c53402ZqA05.A2R(this.A03);
        c53402ZqA05.A2Q(this.A02);
        c53402ZqA05.A0Z(0.6f);
        c53402ZqA05.A1o(c28u);
        EnumC53342Zk enumC53342ZkA01 = this.A0A ? this.A05.A01() : EnumC53342Zk.A0G;
        C53382Zo c53382Zo = c53402ZqA05.A01;
        c53382Zo.A07 = enumC53342ZkA01;
        if (this.A09 != null) {
            c53402ZqA05.A2L(this.A08);
            c53382Zo.A03 = AbstractC165607oQ.A0b(C22663ApP.A01(this, 14));
        }
        AbstractC272018e.A05(68418);
        if (C35791gc.A05(fbUserSession, C18O.A1W(this.A04, NoteTypeEnum.A03))) {
            C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C29X c29xA0P = AbstractC165637oT.A0P(AbstractC165637oT.A0J(C61682qx.A00(AbstractC22361AkM.A0L(null, 1), C0RG.A0N, 1, Double.doubleToRawLongBits(-110.0d)), 380.0d, 0), num, 0);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            NoteUserProfileStyle noteUserProfileStyle = this.A06;
            if (noteUserProfileStyle != null && (list = noteUserProfileStyle.A00) != null) {
                C24892Bn7 c24892Bn7 = new C24892Bn7();
                c24892Bn7.A01 = list;
                c24892Bn7.A00 = 300.0f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V3.A00(c24892Bn7);
            }
            c2h4A0V2.A00(C2H5.A0a(c41681s63, c2h4A0V3, c29xA0P));
            AbstractC22354AkF.A1N(c2h4A0V2, c53402ZqA05);
            c1gbA2N = C2H5.A0a(c41681s62, c2h4A0V2, c29xA01);
        } else {
            c1gbA2N = c53402ZqA05.A2N();
        }
        c2h4A0V.A00(c1gbA2N);
        if (this.A01 != null) {
            C29X c29xA0R = AbstractC22362AkN.A0R(null, AbstractC165607oQ.A0t(num, C28u.FLEX_START, 1));
            long jA04 = AbstractC165617oR.A04();
            C29X c29xA00 = C61682qx.A00(C61682qx.A00(c29xA0R, C0RG.A0j, 1, jA04), C0RG.A15, 1, jA04);
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            Context contextA00 = AbstractC480329m.A00(c2h4A0V4);
            MigColorScheme migColorScheme = this.A03;
            C29X c29xA0P2 = AbstractC165647oU.A0P(AbstractC165637oT.A0T(null, num, new C82483sA(contextA00, migColorScheme, 26.0f, migColorScheme.Az7(), false)), num, 0, Double.doubleToRawLongBits(26.0d));
            C41681s6 c41681s64 = c2h4A0V4.A00;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
            C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V5, 0);
            AbstractC22353AkE.A1D(this.A01, c45761zkA0O, c49312FhA0V, migColorScheme.B7P());
            c49312FhA0V.A0a(20.0f);
            c49312FhA0V.A0p(20.0f);
            c49312FhA0V.A1o(c28u);
            AbstractC165607oQ.A1Q(c2h4A0V5, c49312FhA0V);
            AbstractC165627oS.A1I(C2H5.A0B(c41681s64, c2h4A0V5, c29xA0P2), c41681s62, c2h4A0V4, c2h4A0V, c29xA00);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0O);
    }
}
