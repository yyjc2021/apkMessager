package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.helper.SSOAccountModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$style.C01942;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LsG extends AbstractC63432tz {
    public static final int A04;
    public static final int A05;
    public static final int A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public N1T A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public SSOAccountModel A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    static {
        EnumC45451zD.A06.A00();
        A04 = AbstractC22353AkE.A02();
        A05 = AbstractC22353AkE.A00();
        A06 = EnumC45451zD.A07.A00();
    }

    public LsG() {
        super("AccountLoginSingleSSOComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C1GB c1gbA2N;
        C1GB c1gbA2N2;
        String str;
        int i3;
        FbUserSession fbUserSession = this.A00;
        SSOAccountModel sSOAccountModel = this.A02;
        MigColorScheme migColorScheme = this.A03;
        AbstractC272018e.A05(132700);
        C36571hz c36571hz = (C36571hz) C1C7.A04(fbUserSession, 16670);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass277);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass2772);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.TOP;
        float f = A04;
        c26uA012.A1s(anonymousClass2773, f);
        c26uA012.A0K();
        C28u c28u = C28u.CENTER;
        c26uA012.A2R(c28u);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        String str2 = sSOAccountModel.A06;
        if (str2 != null) {
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) C18N.A0a(str2));
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C53292Zf c53292Zf = AbstractC53282Ze.A01;
            EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
            C89744Gn c89744GnA0G = c41681s6.A0G(LsG.class, "AccountLoginSingleSSOComponent", new Object[]{sSOAccountModel}, -1774171139);
            EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
            C79893nP c79893nP = new C79893nP();
            c79893nP.A00(c28u);
            c79893nP.A01(anonymousClass2773, 150.0f);
            c79893nP.A01(anonymousClass277, AbstractC22353AkE.A02());
            c79893nP.A00(c28u);
            c1gbA2N = new C33Q(fbUserSession, c89744GnA0G, c79893nP.A00, c53292Zf, enumC53302Zg, enumC53302Zg, enumC53342Zk, enumC53342Zk, migColorScheme, immutableListM411of, immutableListM410of, 0, false, false);
        } else if (sSOAccountModel.A01()) {
            Uri uri = sSOAccountModel.A01;
            Preconditions.checkNotNull(uri);
            C195299Jc c195299JcA05 = C179298bo.A05(c41681s6, C01942._name_removed__res_0x7f1f021a);
            c195299JcA05.A2P(fbUserSession);
            c195299JcA05.A01.A01 = ((AbstractC88894Cm) c195299JcA05).A02.A05(EnumC45481zG.A04.resId);
            c195299JcA05.A2Q(c36571hz.A0E(uri, EnumC51172Oe.A0T));
            c195299JcA05.A1s(anonymousClass2773, 150.0f);
            AbstractC165617oR.A1J(c195299JcA05, EnumC45451zD.A04, anonymousClass277);
            c195299JcA05.A1o(c28u);
            c1gbA2N = c195299JcA05.A2N();
        } else {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2S(AbstractC47244Mer.A00(c41681s6.A0C, migColorScheme));
            c49312FhA05.A1s(anonymousClass2773, 150.0f);
            AbstractC165617oR.A1J(c49312FhA05, EnumC45451zD.A04, anonymousClass277);
            EnumC45481zG enumC45481zG = EnumC45481zG.A04;
            c49312FhA05.A1A(enumC45481zG.resId);
            c49312FhA05.A1K(enumC45481zG.resId);
            c1gbA2N = c49312FhA05.A2N();
        }
        c26uA013.A2P(c1gbA2N);
        String str3 = (sSOAccountModel.A00() || sSOAccountModel.A01()) ? sSOAccountModel.A03 : sSOAccountModel.A05;
        C2HE c2heA0d = AbstractC44812L6r.A0d(c41681s6, migColorScheme);
        c2heA0d.A2q(AbstractC165617oR.A0u(c41681s6, str3, 2132024218));
        c2heA0d.A0p(350.0f);
        c2heA0d.A2g(2);
        c2heA0d.A2o(C29T.A06);
        c2heA0d.A2D(true);
        c2heA0d.A2U();
        c2heA0d.A1s(anonymousClass2773, f);
        c2heA0d.A1s(anonymousClass277, f);
        c2heA0d.A2Q();
        AbstractC165607oQ.A1L(c26uA013, c2heA0d);
        c26uA013.A2P(C46158LsT.A05(c41681s6, migColorScheme, f, f, f, sSOAccountModel.A00, true));
        if (sSOAccountModel.A00()) {
            c1gbA2N2 = C26D.A01(c41681s6, null, 0).A00;
        } else {
            C2HE c2heA0d2 = AbstractC44812L6r.A0d(c41681s6, migColorScheme);
            AbstractC22358AkJ.A1R(c2heA0d2, AbstractC165617oR.A0u(c41681s6, sSOAccountModel.A05, sSOAccountModel.A01() ? 2132018864 : 2132018863));
            c2heA0d2.A1s(anonymousClass2773, f);
            c2heA0d2.A1s(anonymousClass277, f);
            c2heA0d2.A2Q();
            c1gbA2N2 = c2heA0d2.A2N();
        }
        c26uA013.A2P(c1gbA2N2);
        c26uA013.A2R(c28u);
        AbstractC22352AkD.A1G(c26uA013, c26uA012);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        if (sSOAccountModel.A00()) {
            Preconditions.checkNotNull(sSOAccountModel.A03);
            str = sSOAccountModel.A03.split("\\s+")[0];
        } else {
            str = sSOAccountModel.A01() ? sSOAccountModel.A02 : sSOAccountModel.A05;
        }
        Preconditions.checkNotNull(str);
        BZL bzlA05 = C25456Bwu.A05(c41681s6);
        bzlA05.A2Q(fbUserSession);
        bzlA05.A2R(EnumC46575MGc.FACEBOOK);
        if (sSOAccountModel.A00()) {
            i3 = 2132017861;
        } else {
            i3 = 2132018856;
            if (sSOAccountModel.A01()) {
                i3 = 2132018855;
            }
        }
        C25456Bwu c25456Bwu = bzlA05.A01;
        c25456Bwu.A00 = i3;
        c25456Bwu.A05 = str;
        bzlA05.A1s(anonymousClass2773, A05);
        float f2 = A06;
        bzlA05.A1s(anonymousClass277, f2);
        bzlA05.A1s(anonymousClass2772, f2);
        AbstractC44812L6r.A1P(c26uA014, c41681s6.A0G(LsG.class, "AccountLoginSingleSSOComponent", new Object[]{sSOAccountModel}, -1774171139), bzlA05);
        BZL bzlA0J = AbstractC44815L6u.A0J(fbUserSession, c41681s6);
        bzlA0J.A2P(2132024902);
        bzlA0J.A1s(anonymousClass2773, f);
        bzlA0J.A1s(anonymousClass277, f2);
        AbstractC44812L6r.A1P(c26uA014, c41681s6.A0E(LsG.class, "AccountLoginSingleSSOComponent", 2037761066), bzlA0J);
        c26uA014.A2S(EnumC49622Gn.FLEX_END);
        AbstractC22352AkD.A1G(c26uA014, c26uA012);
        c26uA012.A2S(EnumC49622Gn.SPACE_BETWEEN);
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        c26uA01.A19(View.MeasureSpec.getSize(i2));
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1774171139) {
            C4AQ c4aq = c89744Gn.A00.A01;
            ((LsG) c4aq).A01.A01((SSOAccountModel) c89744Gn.A03[0]);
            return null;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 2037761066) {
            ((LsG) c89744Gn.A00.A01).A01.A00();
        }
        return null;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A03, this.A02};
    }
}
