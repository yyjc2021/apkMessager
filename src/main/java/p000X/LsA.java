package p000X;

import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes9.dex */
public final class LsA extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44205Ksn A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C47727MnC A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C47736MnL A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC48665NFq A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    public LsA() {
        super("AccountLoginRecSearchRootComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00fb  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C47743MnS c47743MnS;
        C1GB c1gbA2N;
        C1GB c1gbA0L;
        boolean z;
        c41681s6.A0I();
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A05;
        AbstractC48665NFq abstractC48665NFq = this.A04;
        String str = this.A07;
        boolean z2 = this.A08;
        boolean z3 = this.A09;
        String str2 = this.A06;
        C47736MnL c47736MnL = this.A03;
        InterfaceC44205Ksn interfaceC44205Ksn = this.A00;
        C47727MnC c47727MnC = this.A02;
        int size = View.MeasureSpec.getSize(i2);
        C22826AsK c22826AsKA0O = AbstractC44814L6t.A0O(interfaceC44205Ksn, c41681s6);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass277);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass2772);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.HORIZONTAL;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass2773);
        c26uA01.A1F(size);
        C46134Lro c46134LroA07 = C46134Lro.A07(fbUserSession, c41681s6, abstractC48665NFq);
        c46134LroA07.A2P(2132017830);
        C46132Lrm c46132LrmA06 = C46134Lro.A06(fbUserSession, c26uA01, c41681s6, abstractC48665NFq, c46134LroA07);
        c46132LrmA06.A2O(2132017829);
        C46132Lrm.A06(c26uA01, c46132LrmA06);
        if (z3) {
            IJW ijwA05 = C38691IVg.A05(c41681s6);
            c47743MnS = c47736MnL.A00;
            C38691IVg c38691IVg = ijwA05.A01;
            c38691IVg.A05 = c47743MnS;
            ijwA05.A02.set(0);
            ijwA05.A2A("phone_number_email_field");
            c38691IVg.A08 = "contact_point_field_tag";
            c38691IVg.A07 = ((AbstractC88894Cm) ijwA05).A02.A0C(2132024875);
            ijwA05.A01.A03 = c41681s6.A0E(LsA.class, "AccountLoginRecSearchRootComponent", -476912923);
            ijwA05.A01.A04 = c41681s6.A0E(LsA.class, "AccountLoginRecSearchRootComponent", 96515278);
            c1gbA2N = ijwA05.A2N();
            if (!AbstractC29281Ij.A0A(str2) && AbstractC29281Ij.A0A(c47743MnS.A00)) {
                if (str2 != null) {
                    c47743MnS.A00 = str2;
                }
                if (c47727MnC != null) {
                    String strTrim = c47743MnS.A00.trim();
                    LtJ ltJ = c47727MnC.A00;
                    ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltJ).A02).A06 = strTrim;
                    if (ltJ.A05) {
                        ltJ.A05 = false;
                        ltJ.A1d();
                    }
                }
            }
        } else {
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            C2HE c2heA0c = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
            c2heA0c.A2d();
            c2heA0c.A2U();
            c47743MnS = c47736MnL.A00;
            c2heA0c.A2q(c47743MnS.A00);
            c2heA0c.A2M(false);
            AbstractC165617oR.A1J(c2heA0c, EnumC45451zD.A05, anonymousClass2773);
            AbstractC165607oQ.A1L(c26uA012, c2heA0c);
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
            AbstractC165617oR.A1J(c26uA012, enumC45451zD2, anonymousClass277);
            AbstractC165617oR.A1J(c26uA012, enumC45451zD2, anonymousClass2772);
            c1gbA2N = c26uA012.A00;
        }
        c26uA01.A2P(c1gbA2N);
        if (TextUtils.isEmpty(str)) {
            c1gbA0L = C26D.A01(c41681s6, null, 0).A00;
        } else {
            C2HE c2heA0c2 = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
            c2heA0c2.A28("android.view.View");
            c2heA0c2.A2q(str);
            c1gbA0L = AbstractC44815L6u.A0L(c2heA0c2);
        }
        AbstractC44815L6u.A1H(c26uA01, c1gbA0L, c41681s6);
        float fA02 = AbstractC22353AkE.A02();
        BZL bzlA0I = AbstractC44815L6u.A0I(fbUserSession, c41681s6);
        bzlA0I.A2P(2132017846);
        bzlA0I.A2A("continue_button");
        if (!AbstractC44814L6t.A1Y(c47743MnS.A00)) {
            z = z2 ? false : true;
        }
        bzlA0I.A01.A06 = z;
        bzlA0I.A1s(anonymousClass277, fA02);
        bzlA0I.A1s(anonymousClass2772, 0.0f);
        AbstractC44812L6r.A1P(c26uA01, c41681s6.A0E(LsA.class, "AccountLoginRecSearchRootComponent", 57598607), bzlA0I);
        c22826AsKA0O.A2R(c26uA01.A00);
        c22826AsKA0O.A1l(c41681s6.A0E(LsA.class, "AccountLoginRecSearchRootComponent", -936136569));
        return c22826AsKA0O.A2N();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        LithoView lithoView;
        View viewA00;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -936136569:
                C47727MnC c47727MnC = ((LsA) c89744Gn.A00.A01).A02;
                if (c47727MnC != null && (lithoView = ((AbstractC46195Lt5) c47727MnC.A00).A00) != null && (viewA00 = JD8.A00(lithoView, "contact_point_field_tag")) != null) {
                    viewA00.requestFocus();
                    AbstractC1072652a.A02(viewA00);
                    return null;
                }
                return null;
            case -476912923:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                String str = ((C40718JPl) obj).A01;
                C47727MnC c47727MnC2 = ((LsA) c4aq).A02;
                if (c47727MnC2 != null) {
                    String strTrim = str.trim();
                    LtJ ltJ = c47727MnC2.A00;
                    ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltJ).A02).A06 = strTrim;
                    if (ltJ.A05) {
                        ltJ.A05 = false;
                        ltJ.A1d();
                    }
                }
                if (c41681s6.A02 != null) {
                    c41681s6.A0T(AbstractC22359AkK.A0N(), "updateState:AccountLoginRecSearchRootComponent.increaseUiVersion");
                    return null;
                }
                return null;
            case 57598607:
                C47727MnC c47727MnC3 = ((LsA) c89744Gn.A00.A01).A02;
                if (c47727MnC3 != null) {
                    LtJ ltJ2 = c47727MnC3.A00;
                    LtJ.A03(ltJ2);
                    LtJ.A04(ltJ2, EnumC46611MHt.A2M);
                    return null;
                }
                return null;
            case 96515278:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                int i = ((JRT) obj).A00;
                LsA lsA = (LsA) c4aq2;
                C47736MnL c47736MnL = lsA.A03;
                C47727MnC c47727MnC4 = lsA.A02;
                if (c47727MnC4 == null || i != 6 || AbstractC44814L6t.A1Y(c47736MnL.A00.A00)) {
                    z = false;
                } else {
                    LtJ ltJ3 = c47727MnC4.A00;
                    LtJ.A03(ltJ3);
                    LtJ.A04(ltJ3, EnumC46611MHt.A2M);
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C46160LsV();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A01, Boolean.valueOf(this.A08), this.A06, this.A07, this.A02, this.A04, this.A00, Boolean.valueOf(this.A09), this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
