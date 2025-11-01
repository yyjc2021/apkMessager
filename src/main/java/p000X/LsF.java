package p000X;

import android.view.View;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueNewSSOInstagram;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LsF extends AbstractC63432tz {
    public static final int A04;
    public static final int A05;
    public static final int A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public LinkedFbUserFromIgSessionInfo A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C47725MnA A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    static {
        EnumC45451zD.A06.A00();
        A04 = AbstractC22353AkE.A02();
        A05 = AbstractC22353AkE.A00();
        A06 = EnumC45451zD.A07.A00();
    }

    public LsF() {
        super("AccountLoginNewSSOInstagramComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        FbUserSession fbUserSession = this.A01;
        LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo = this.A00;
        MigColorScheme migColorScheme = this.A03;
        AbstractC272018e.A05(132700);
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
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) C18N.A0a(linkedFbUserFromIgSessionInfo.A02));
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C53292Zf c53292Zf = AbstractC53282Ze.A01;
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        C89744Gn c89744GnA0E = c41681s6.A0E(LsF.class, "AccountLoginNewSSOInstagramComponent", 1499561651);
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        C79893nP c79893nP = new C79893nP();
        c79893nP.A00(c28u);
        c79893nP.A01(anonymousClass2773, 150.0f);
        c79893nP.A01(anonymousClass277, AbstractC22353AkE.A02());
        c79893nP.A00(c28u);
        c26uA013.A2P(new C33Q(fbUserSession, c89744GnA0E, c79893nP.A00, c53292Zf, enumC53302Zg, enumC53302Zg, enumC53342Zk, enumC53342Zk, migColorScheme, immutableListM411of, immutableListM410of, 0, false, false));
        String str = linkedFbUserFromIgSessionInfo.A03;
        C2HE c2heA0d = AbstractC44812L6r.A0d(c41681s6, migColorScheme);
        c2heA0d.A2q(AbstractC165617oR.A0u(c41681s6, str, 2132024218));
        c2heA0d.A0p(190.0f);
        c2heA0d.A2g(2);
        c2heA0d.A2o(C29T.A06);
        c2heA0d.A2D(true);
        c2heA0d.A2U();
        c2heA0d.A1s(anonymousClass2773, f);
        c2heA0d.A1s(anonymousClass277, f);
        c2heA0d.A2Q();
        AbstractC165607oQ.A1L(c26uA013, c2heA0d);
        c26uA013.A2P(C46158LsT.A05(c41681s6, migColorScheme, f, f, f, linkedFbUserFromIgSessionInfo.A00, true));
        c26uA013.A2R(c28u);
        AbstractC22352AkD.A1G(c26uA013, c26uA012);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        String str2 = str.split("\\s+")[0];
        BZL bzlA05 = C25456Bwu.A05(c41681s6);
        bzlA05.A2Q(fbUserSession);
        bzlA05.A2R(EnumC46575MGc.FACEBOOK);
        C25456Bwu c25456Bwu = bzlA05.A01;
        c25456Bwu.A00 = 2132017861;
        c25456Bwu.A05 = str2;
        bzlA05.A1s(anonymousClass2773, A05);
        float f2 = A06;
        bzlA05.A1s(anonymousClass277, f2);
        bzlA05.A1s(anonymousClass2772, f2);
        AbstractC44812L6r.A1P(c26uA014, c41681s6.A0E(LsF.class, "AccountLoginNewSSOInstagramComponent", 57598607), bzlA05);
        BZL bzlA0J = AbstractC44815L6u.A0J(fbUserSession, c41681s6);
        bzlA0J.A2P(2132024902);
        bzlA0J.A1s(anonymousClass2773, f);
        bzlA0J.A1s(anonymousClass277, f2);
        AbstractC44812L6r.A1P(c26uA014, c41681s6.A0E(LsF.class, "AccountLoginNewSSOInstagramComponent", 2037761066), bzlA0J);
        c26uA014.A2S(EnumC49622Gn.FLEX_END);
        AbstractC22352AkD.A1G(c26uA014, c26uA012);
        c26uA012.A2S(EnumC49622Gn.SPACE_BETWEEN);
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        c26uA01.A19(View.MeasureSpec.getSize(i2));
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C47725MnA c47725MnA;
        NPK npkA0J;
        EnumC46611MHt enumC46611MHt;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 57598607:
                c47725MnA = ((LsF) c89744Gn.A00.A01).A02;
                npkA0J = AbstractC44810L6p.A0J(c47725MnA.A00.A02);
                enumC46611MHt = EnumC46611MHt.A0k;
                break;
            case 1499561651:
                c47725MnA = ((LsF) c89744Gn.A00.A01).A02;
                npkA0J = AbstractC44810L6p.A0J(c47725MnA.A00.A02);
                enumC46611MHt = EnumC46611MHt.A0q;
                break;
            case 2037761066:
                C46187Lsx c46187Lsx = ((LsF) c89744Gn.A00.A01).A02.A00;
                AbstractC44810L6p.A0J(c46187Lsx.A02).A0A(EnumC46611MHt.A0o);
                c46187Lsx.A1b(EnumC46585MGs.A07);
                return null;
            default:
                return null;
        }
        npkA0J.A0A(enumC46611MHt);
        C46187Lsx c46187Lsx2 = c47725MnA.A00;
        LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo = ((AccountLoginSegueNewSSOInstagram) ((AbstractC44967LEr) c46187Lsx2).A02).A01;
        AnonymousClass066.A00(linkedFbUserFromIgSessionInfo);
        AnonymousClass066.A00(((AccountLoginSegueNewSSOInstagram) ((AbstractC44967LEr) c46187Lsx2).A02).A02);
        c46187Lsx2.A01.A06(new PasswordCredentials(linkedFbUserFromIgSessionInfo.A02, C0RG.A03, ((AccountLoginSegueNewSSOInstagram) ((AbstractC44967LEr) c46187Lsx2).A02).A02), "ig_sso_login", 2132017811);
        return null;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01, this.A00, this.A03};
    }
}
