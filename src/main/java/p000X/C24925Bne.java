package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Bne, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24925Bne extends C1H4 {
    public static final long A03 = AbstractC165627oS.A0F();
    public FbUserSession A00;
    public HighlightsFeedContent A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        C24750yX.A0G(c479229a, 0);
        HighlightsFeedContent highlightsFeedContent = this.A01;
        CLU cluA00 = AbstractC27691D0a.A00(highlightsFeedContent);
        int iOrdinal = cluA00 == null ? -1 : cluA00.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || (str = highlightsFeedContent.A0M) == null || str.length() == 0) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6, str, 0);
        c2heA0f.A2p(this.A02);
        AbstractC22352AkD.A1O(c2heA0f);
        c2heA0f.A2V();
        c2heA0f.A2R();
        c2heA0f.A2l(C29W.A08);
        c2heA0f.A2g(1);
        C2H9 c2h9A2N = c2heA0f.A2N();
        ((C27467Cvb) AbstractC272018e.A05(82685)).A00("HighlightsFeedBannerComponent.render");
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0D, 0, A03);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0T = AbstractC22362AkN.A0T(null, AbstractC165607oQ.A0s(C0RG.A00, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190002)), 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC22362AkN.A1O(c41681s62, c2h4A0V, c29xA0T);
        AbstractC22363AkO.A1J(c2h4A0V, C01882._name_removed__res_0x7f19001b);
        AbstractC165627oS.A1I(c2h9A2N, c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, AbstractC22361AkM.A0I(null));
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA00);
    }
}
