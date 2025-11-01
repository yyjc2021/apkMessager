package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Evt */
/* loaded from: classes7.dex */
public final class C31927Evt extends C1H4 {
    public FbUserSession A00;
    public C206229qL A01;
    public EnumC179158bX A02;
    public MigColorScheme A03;
    public Integer A04;

    /* JADX WARN: Removed duplicated region for block: B:51:0x009b  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        String string;
        int i2;
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(148062);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        EnumC179158bX enumC179158bX = this.A02;
        Integer num = this.A04;
        int iA04 = AbstractC93754aD.A04(context, enumC179158bX, 1);
        C24750yX.A0G(num, 3);
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        int iA03 = ((D9f) C272118f.A01(69450)).A03(COA.A0v, this.A03);
        C41681s6 c41681s62 = c2h4A00.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A2R(iA03);
        c2h4A00.A00(c49312FhA05.A2N());
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        AbstractC203369kf abstractC203369kf = AbstractC203369kf.$redex_init_class;
        int iOrdinal = enumC179158bX.ordinal();
        if (iOrdinal == 0) {
            i = 2132022846;
        } else if (iOrdinal == 1) {
            i = 2132022845;
        } else {
            if (iOrdinal == iA04) {
                string = C18O.A0f(context, context.getString(num == C0RG.A00 ? 2132017784 : 2132017804), 2132022842);
                C24750yX.A0C(string);
                AbstractC22358AkJ.A1T(c2heA05, string);
                c2heA05.A2Q();
                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                AbstractC93744aC.A1E(c2heA05, enumC45451zD);
                MigColorScheme migColorScheme = this.A03;
                c2heA05.A2p(migColorScheme);
                c2heA05.A2D(true);
                c2heA05.A28(C18M.A00(68));
                c2heA05.A2s(true);
                AbstractC93744aC.A1H(c2h4A00, c2heA05);
                C2HE c2heA052 = C2H9.A05(c41681s62, 0);
                if (iOrdinal != 0 || iOrdinal == 1 || iOrdinal == iA04) {
                    i2 = 2132022839;
                } else if (iOrdinal != 4) {
                    i2 = 2132022838;
                    if (iOrdinal == 3) {
                    }
                } else {
                    i2 = 2132022840;
                }
                c2heA052.A2q(AbstractC165627oS.A14(context, context.getString(2132018603), i2));
                c2heA052.A2Z();
                C29V c29v = C29V.A0B;
                c2heA052.A2n(c29v);
                AbstractC93744aC.A1E(c2heA052, AbstractC22356AkH.A0P(migColorScheme, c2heA052));
                AbstractC165617oR.A1G(c2heA052, EnumC45451zD.A03);
                AbstractC165617oR.A1H(c2heA052, enumC45451zD);
                c2heA052.A2s(true);
                AbstractC93744aC.A1H(c2h4A00, c2heA052);
                c2h4A00.A00(new C25098BqR(null, c29v, new Gw3(this, 12), EnumC94054aj.A02, migColorScheme, C18N.A0t(context, 2132022841), null, null, null, true));
                C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s62);
                c22934Au6A05.A2T(C18N.A0t(context, 2132020939));
                c22934Au6A05.A2R(migColorScheme);
                c22934Au6A05.A2Q(new A8B(this, 68));
                return AbstractC165617oR.A0H(c22934Au6A05.A2N(), c41681s6, c2h4A00);
            }
            if (iOrdinal != 4) {
                i = 2132022844;
                if (iOrdinal != 3) {
                    i = 2132022843;
                }
            } else {
                i = 2132022847;
            }
        }
        string = context.getString(i);
        C24750yX.A0C(string);
        AbstractC22358AkJ.A1T(c2heA05, string);
        c2heA05.A2Q();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        AbstractC93744aC.A1E(c2heA05, enumC45451zD2);
        MigColorScheme migColorScheme2 = this.A03;
        c2heA05.A2p(migColorScheme2);
        c2heA05.A2D(true);
        c2heA05.A28(C18M.A00(68));
        c2heA05.A2s(true);
        AbstractC93744aC.A1H(c2h4A00, c2heA05);
        C2HE c2heA0522 = C2H9.A05(c41681s62, 0);
        if (iOrdinal != 0) {
            i2 = 2132022839;
        }
        c2heA0522.A2q(AbstractC165627oS.A14(context, context.getString(2132018603), i2));
        c2heA0522.A2Z();
        C29V c29v2 = C29V.A0B;
        c2heA0522.A2n(c29v2);
        AbstractC93744aC.A1E(c2heA0522, AbstractC22356AkH.A0P(migColorScheme2, c2heA0522));
        AbstractC165617oR.A1G(c2heA0522, EnumC45451zD.A03);
        AbstractC165617oR.A1H(c2heA0522, enumC45451zD2);
        c2heA0522.A2s(true);
        AbstractC93744aC.A1H(c2h4A00, c2heA0522);
        c2h4A00.A00(new C25098BqR(null, c29v2, new Gw3(this, 12), EnumC94054aj.A02, migColorScheme2, C18N.A0t(context, 2132022841), null, null, null, true));
        C22934Au6 c22934Au6A052 = C22933Au5.A05(c41681s62);
        c22934Au6A052.A2T(C18N.A0t(context, 2132020939));
        c22934Au6A052.A2R(migColorScheme2);
        c22934Au6A052.A2Q(new A8B(this, 68));
        return AbstractC165617oR.A0H(c22934Au6A052.A2N(), c41681s6, c2h4A00);
    }
}
