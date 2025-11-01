package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bhg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24555Bhg extends C1H4 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C5AC A03;
    public MigColorScheme A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2H9 c2h9A2N;
        C24750yX.A0G(c479229a, 0);
        User userA0Y = C18P.A0Y();
        if (userA0Y == null) {
            return C2H5.A00(c479229a.A06);
        }
        View.OnLongClickListener onLongClickListener = (View.OnLongClickListener) C2J4.A00(c479229a, C22472AmC.A09(c479229a, this, userA0Y, 30), new Object[]{userA0Y, Boolean.valueOf(AbstractC93754aD.A1Y(this.A02))});
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0G = AbstractC22362AkN.A0G(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1)), AbstractC22352AkD.A00(EnumC45451zD.A06), 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C2H9 c2h9A2N2 = null;
        C29X c29xA0K = AbstractC22363AkO.A0K(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1)), EnumC45451zD.A05, 0);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        AbstractC272018e.A05(68671);
        C41681s6 c41681s65 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
        C53402Zq c53402ZqA05 = C53382Zo.A05(c2h4A0V5.A00);
        c53402ZqA05.A2P(this.A00);
        c53402ZqA05.A2S(userA0Y.A0n);
        c53402ZqA05.A2R(this.A04);
        C53292Zf c53292Zf = AbstractC53282Ze.A00;
        c53402ZqA05.A2Q(c53292Zf);
        c53402ZqA05.A01.A07 = EnumC53342Zk.A0G;
        c53402ZqA05.A2E(true);
        AbstractC165617oR.A1L(c53402ZqA05, new ECa(this, 42));
        AbstractC22354AkF.A1N(c2h4A0V5, c53402ZqA05);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        C49332Fj c49332FjA0L = AbstractC22359AkK.A0L(this, 41);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num2 = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(null, num2, c2gd, 1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(-6.0d);
        C29X c29xA0V = AbstractC22362AkN.A0V(c29xA01, AbstractC165607oQ.A0s(num2, 1, jDoubleToRawLongBits), 1, jDoubleToRawLongBits);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24327Be0 c24327Be0 = new C24327Be0();
        c24327Be0.A00 = fbUserSession;
        c24327Be0.A03 = migColorScheme;
        c24327Be0.A01 = c49332FjA0L;
        c24327Be0.A02 = c29xA0V;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C1GB c1gbA0Y = AbstractC22354AkF.A0Y(c24327Be0, c41681s65, c2h4A0V5);
        FbUserSession fbUserSession2 = this.A00;
        if (C18N.A1X(C1CO.A0B(fbUserSession2, 0), 36324471157642848L)) {
            int[] iArr = C25169Bra.A06;
            String str = userA0Y.A17;
            C24750yX.A0C(str);
            C24750yX.A0D(c53292Zf);
            c1gbA0Y = new C25169Bra(fbUserSession2, c1gbA0Y, CJJ.A02, c53292Zf, str, new C22377Akd(this, 7));
        }
        AbstractC22359AkK.A1H(c1gbA0Y, c41681s64, c2h4A0V4, c2h4A0V3);
        C29T c29t = C29T.A07;
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s64);
        C41681s6 c41681s66 = c2h4A0V6.A00;
        C24053BZa c24053BZaA05 = C25476BxE.A05(c41681s66);
        c24053BZaA05.A2S(this.A00);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C18O.A13(c24053BZaA05, enumC45451zD, anonymousClass277);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        C18O.A13(c24053BZaA05, enumC45451zD2, anonymousClass2772);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.END;
        C18O.A13(c24053BZaA05, enumC45451zD, anonymousClass2773);
        c24053BZaA05.A2T(AbstractC22353AkE.A0z(userA0Y));
        c24053BZaA05.A2P(AbstractC165607oQ.A03(c29t));
        MigColorScheme migColorScheme2 = this.A04;
        c24053BZaA05.A2Q(migColorScheme2.B7S());
        c24053BZaA05.A2R(AbstractC22360AkL.A0E(c2h4A0V6, c29t));
        c24053BZaA05.A01.A05 = onLongClickListener;
        c2h4A0V6.A00(c24053BZaA05.A2N());
        String str2 = this.A03.A09;
        if (str2 != null) {
            C2HE c2heA05 = C2H9.A05(c41681s66, 0);
            C18O.A13(c2heA05, enumC45451zD2, anonymousClass2772);
            C18O.A13(c2heA05, enumC45451zD, anonymousClass2773);
            c2heA05.A2q(str2);
            c2heA05.A2o(c29t);
            c2heA05.A2U();
            c2heA05.A2p(migColorScheme2);
            c2heA05.A2D(false);
            c2h9A2N2 = c2heA05.A2N();
        }
        AbstractC22359AkK.A1H(c2h9A2N2, c41681s64, c2h4A0V6, c2h4A0V3);
        String strA01 = ((C8Ut) C273418w.A0D(this.A01)).A01(this.A00, userA0Y, false, C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136151110880L));
        if (strA01 != null) {
            C2HE c2heA052 = C2H9.A05(c41681s64, 0);
            AbstractC22358AkJ.A1R(c2heA052, strA01);
            c2heA052.A2p(this.A04);
            c2heA052.A2Q();
            c2heA052.A2v(true);
            AbstractC165617oR.A1J(c2heA052, EnumC45451zD.A07, anonymousClass2772);
            AbstractC165617oR.A1H(c2heA052, enumC45451zD);
            c2h9A2N = c2heA052.A2N();
        } else {
            c2h9A2N = null;
        }
        c2h4A0V3.A00(c2h9A2N);
        if (C18P.A1P(66275)) {
            C114035Wo c114035WoA06 = C114025Wn.A06(c41681s64);
            c114035WoA06.A2Q(this.A00);
            c114035WoA06.A2P(2132030875);
            c114035WoA06.A0r(20.0f);
            AbstractC165617oR.A1L(c114035WoA06, new ECa(this, 43));
            c114035WoA06.A2R(this.A04);
            c2h4A0V3.A00(c114035WoA06.A2N());
        }
        AbstractC22359AkK.A1H(C2H5.A0E(c41681s63, c2h4A0V3, c29xA0K), c41681s62, c2h4A0V2, c2h4A0V);
        return AbstractC165607oQ.A0Z(this.A03.A01, c41681s6, c2h4A0V, c29xA0G);
    }
}
