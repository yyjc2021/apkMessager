package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.defaulteb.bottomsheet.EbDefaultUpsellBottomSheetViewModel$Lce;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BeQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24353BeQ extends C1H4 {
    public FbUserSession A00;
    public EbDefaultUpsellBottomSheetViewModel$Lce A01;
    public C26828CkD A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        List list;
        EbDefaultUpsellBottomSheetViewModel$Lce.Content content;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A03)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c2h4A0V.A00, zA1b);
        c93934aXA0X.A2T(this.A03);
        c93934aXA0X.A2a(zA1b);
        C28261DSh.A03(c93934aXA0X, this, 81);
        c93934aXA0X.A2U(EnumC34121dP.A06);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X);
        MigColorScheme migColorScheme = this.A03;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132021490);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132021489);
        EbDefaultUpsellBottomSheetViewModel$Lce ebDefaultUpsellBottomSheetViewModel$Lce = this.A01;
        if (!(ebDefaultUpsellBottomSheetViewModel$Lce instanceof EbDefaultUpsellBottomSheetViewModel$Lce.Content) || (content = (EbDefaultUpsellBottomSheetViewModel$Lce.Content) ebDefaultUpsellBottomSheetViewModel$Lce) == null || (list = (List) content.A00) == null) {
            list = C17700kr.A00;
        }
        CAS cas = new CAS();
        cas.A00 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, new BW5(new BT7(DFG.A00(this, 91), null, AbstractC480029j.A08(c2h4A0V, 2132021488), null), cas, strA082, null, strA08, null, true, true), null, migColorScheme, zA1b), c41681s6, c2h4A0V, c29xA00);
    }
}
