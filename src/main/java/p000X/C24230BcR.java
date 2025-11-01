package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BcR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24230BcR extends C1H4 {
    public FbUserSession A00;
    public C195009Hp A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132021316);
        CAZ cazA00 = CAZ.A00(COA.A0B, null);
        EFW efwA0p = AbstractC165627oS.A0p();
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132024630);
        C195009Hp c195009Hp = this.A01;
        String strA09 = AbstractC480029j.A09(c2h4A0V2, c195009Hp.A03, 2132021315);
        Context contextA09 = AbstractC22353AkE.A09(c2h4A0V2);
        AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(contextA09, (View.OnClickListener) c195009Hp.A00, this.A02, efwA0p);
        C0DK c0dkA0D = AbstractC22361AkM.A0D(contextA09, strA09);
        c0dkA0D.A03(" ");
        c0dkA0D.A05(abstractC30254EFdA0h, 33);
        String strReplace = strA082.replace(' ', '\u00a0');
        C24750yX.A0C(strReplace);
        BW5 bw5 = new BW5(null, cazA00, AbstractC22359AkK.A0C(c0dkA0D, strReplace), null, strA08, null, true, true);
        CJ9 cj9 = CJ9.A03;
        C29Y c29y = C29X.A02;
        AbstractC165627oS.A1G(new C25014Bp5(AbstractC22363AkO.A0L(null, EnumC45451zD.A08, 0), cj9, bw5, null, migColorScheme, false), c41681s6, c2h4A0V2, c2h4A0V);
        C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s6);
        c22790ArhA05.A1o(C28u.STRETCH);
        c22790ArhA05.A0R();
        c22790ArhA05.A12(AbstractC22353AkE.A02());
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC22355AkG.A1G(c22790ArhA05, enumC45451zD, anonymousClass277);
        AbstractC22355AkG.A1G(c22790ArhA05, enumC45451zD, AnonymousClass277.END);
        c22790ArhA05.A2O(AbstractC165607oQ.A00());
        C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
        C195009Hp c195009Hp2 = this.A01;
        c22765ArHA05.A2T(AbstractC480029j.A09(c2h4A0V, c195009Hp2.A03, 2132032627));
        MigColorScheme migColorScheme2 = this.A02;
        c22765ArHA05.A2R(migColorScheme2);
        c22790ArhA05.A2Q(C22765ArH.A06((View.OnClickListener) c195009Hp2.A02, c22765ArHA05));
        C22765ArH c22765ArHA052 = C22766ArI.A05(c41681s6);
        c22765ArHA052.A2T(AbstractC480029j.A08(c2h4A0V, 2132032628));
        c22765ArHA052.A2R(migColorScheme2);
        C22789Arg c22789ArgA06 = C22790Arh.A06(C22765ArH.A06((View.OnClickListener) c195009Hp2.A01, c22765ArHA052), c22790ArhA05);
        C24750yX.A0C(c22789ArgA06);
        c2h4A0V.A00(c22789ArgA06);
        return C2H5.A04(c41681s6A0N, c2h4A0V);
    }
}
