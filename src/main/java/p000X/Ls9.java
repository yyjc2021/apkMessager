package p000X;

import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRegSoftMatchLogin;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes9.dex */
public final class Ls9 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44205Ksn A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C47733MnI A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C48026MsJ A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC48665NFq A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public RecoveredAccount A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    public Ls9() {
        super("AccountRegSoftmatchLoginComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0180  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C1GB c1gbA2N;
        EnumC45451zD enumC45451zD;
        float f;
        C47923MqY c47923MqY;
        C1GE c1ge;
        Class<Ls9> cls;
        String str;
        C1GB c1gbA0L;
        boolean z;
        C1GB c1gbA2N2;
        C1GB c1gbA0L2;
        c41681s6.A0I();
        FbUserSession fbUserSession = this.A01;
        RecoveredAccount recoveredAccount = this.A05;
        AbstractC48665NFq abstractC48665NFq = this.A04;
        String str2 = this.A07;
        boolean z2 = this.A08;
        C48026MsJ c48026MsJ = this.A03;
        MigColorScheme migColorScheme = this.A06;
        InterfaceC44205Ksn interfaceC44205Ksn = this.A00;
        int size = View.MeasureSpec.getSize(i2);
        C22826AsK c22826AsKA0O = AbstractC44814L6t.A0O(interfaceC44205Ksn, c41681s6);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        int iA00 = enumC45451zD2.A00();
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A07;
        enumC45451zD3.A00();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        EnumC45451zD enumC45451zD4 = EnumC45451zD.A06;
        C18O.A13(c26uA01, enumC45451zD4, anonymousClass277);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        C18O.A13(c26uA01, enumC45451zD4, anonymousClass2772);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.HORIZONTAL;
        C18O.A13(c26uA01, enumC45451zD4, anonymousClass2773);
        c26uA01.A1F(size);
        c26uA01.A2U();
        int i3 = recoveredAccount.A00;
        if (i3 == 0) {
            C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s6);
            c53402ZqA05.A2P(fbUserSession);
            c53402ZqA05.A0p(100.0f);
            c53402ZqA05.A0a(100.0f);
            c53402ZqA05.A2Q(AbstractC53282Ze.A00);
            c53402ZqA05.A1s(anonymousClass277, 60.0f);
            c53402ZqA05.A2S(C18N.A0a(recoveredAccount.A01));
            c53402ZqA05.A2R(migColorScheme);
            c1gbA2N = c53402ZqA05.A2N();
        } else {
            c1gbA2N = C26D.A01(c41681s6, null, 0).A00;
        }
        c26uA01.A2P(c1gbA2N);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        if (i3 == 0) {
            C2HE c2heA0c = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
            c2heA0c.A2d();
            c2heA0c.A2U();
            c2heA0c.A2q(recoveredAccount.A03);
            c2heA0c.A2M(false);
            c2heA0c.A1s(anonymousClass277, 36.0f);
            AbstractC165617oR.A1J(c2heA0c, enumC45451zD3, anonymousClass2772);
            AbstractC165617oR.A1J(c2heA0c, enumC45451zD2, anonymousClass2773);
            AbstractC165607oQ.A1L(c26uA012, c2heA0c);
            enumC45451zD = EnumC45451zD.A04;
            float fA02 = AbstractC165607oQ.A02(enumC45451zD);
            f = 0.0f;
            AnonymousClass273 anonymousClass273A05 = AnonymousClass271.A05(c41681s6);
            anonymousClass273A05.A19(1);
            anonymousClass273A05.A2V();
            anonymousClass273A05.A15(1442840576);
            anonymousClass273A05.A1s(anonymousClass277, fA02);
            AbstractC165617oR.A1J(anonymousClass273A05, enumC45451zD3, anonymousClass2773);
            anonymousClass273A05.A1s(anonymousClass2772, 0.0f);
            c26uA012.A2P(anonymousClass273A05.A00);
            float fA022 = AbstractC165607oQ.A02(enumC45451zD3);
            C46133Lrn c46133LrnA05 = C46157LsS.A05(c41681s6);
            C47923MqY c47923MqY2 = c48026MsJ.A02;
            c47923MqY = c47923MqY2;
            c46133LrnA05.A2P(c47923MqY2);
            c46133LrnA05.A2A("password_field");
            c46133LrnA05.A2O(2132022470);
            c46133LrnA05.A01.A00 = 6;
            c46133LrnA05.A1s(anonymousClass277, 0.0f);
            c46133LrnA05.A1s(anonymousClass2772, 0.0f);
            c46133LrnA05.A1t(anonymousClass2773, fA022);
            c46133LrnA05.A01.A06 = "password_field_tag";
            c1ge = C1GE.A03;
            cls = Ls9.class;
            str = "AccountRegSoftmatchLoginComponent";
            c46133LrnA05.A01.A02 = c41681s6.A0E(cls, "AccountRegSoftmatchLoginComponent", 1196116736);
            c46133LrnA05.A01.A01 = c41681s6.A0E(cls, "AccountRegSoftmatchLoginComponent", 96515278);
            c46133LrnA05.A1l(c41681s6.A0E(cls, "AccountRegSoftmatchLoginComponent", 1439388882));
            c26uA012.A2P(C46133Lrn.A06(c46133LrnA05));
            float fA023 = AbstractC165607oQ.A02(enumC45451zD);
            if (TextUtils.isEmpty(str2)) {
                c1gbA0L2 = C26D.A01(c41681s6, null, 0).A00;
            } else {
                C2HE c2heA0c2 = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
                c2heA0c2.A28("android.view.View");
                c2heA0c2.A2q(str2);
                c2heA0c2.A1s(anonymousClass277, 0.0f);
                c2heA0c2.A1s(anonymousClass2772, fA023);
                c1gbA0L2 = AbstractC44815L6u.A0L(c2heA0c2);
            }
            c26uA012.A2P(c1gbA0L2);
        } else {
            String str3 = recoveredAccount.A03;
            C46134Lro c46134LroA07 = C46134Lro.A07(fbUserSession, c41681s6, abstractC48665NFq);
            c46134LroA07.A2Q(new Object[]{str3}, 2132029768);
            C46132Lrm c46132LrmA06 = C46134Lro.A06(fbUserSession, c26uA012, c41681s6, abstractC48665NFq, c46134LroA07);
            c46132LrmA06.A2O(2132029767);
            C46132Lrm.A06(c26uA012, c46132LrmA06);
            float fA024 = AbstractC165607oQ.A02(EnumC45451zD.A03);
            enumC45451zD = EnumC45451zD.A04;
            float fA025 = AbstractC165607oQ.A02(enumC45451zD);
            AnonymousClass273 anonymousClass273A052 = AnonymousClass271.A05(c41681s6);
            anonymousClass273A052.A0F();
            C18O.A13(anonymousClass273A052, enumC45451zD2, anonymousClass2773);
            C2HE c2heA0c3 = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
            c2heA0c3.A2d();
            c2heA0c3.A2U();
            c2heA0c3.A2q(str3);
            c2heA0c3.A2M(false);
            c2heA0c3.A1s(anonymousClass277, fA024);
            c2heA0c3.A1s(anonymousClass2772, fA025);
            AbstractC22355AkG.A1O(anonymousClass273A052, c2heA0c3);
            c26uA012.A2P(anonymousClass273A052.A00);
            f = 0.0f;
            AnonymousClass273 anonymousClass273A053 = AnonymousClass271.A05(c41681s6);
            anonymousClass273A053.A19(1);
            anonymousClass273A053.A2V();
            anonymousClass273A053.A15(1442840576);
            anonymousClass273A053.A1s(anonymousClass277, 0.0f);
            AbstractC165617oR.A1J(anonymousClass273A053, enumC45451zD3, anonymousClass2773);
            anonymousClass273A053.A1s(anonymousClass2772, 0.0f);
            c26uA012.A2P(anonymousClass273A053.A00);
            float fA026 = AbstractC165607oQ.A02(enumC45451zD3);
            C46133Lrn c46133LrnA052 = C46157LsS.A05(c41681s6);
            C47923MqY c47923MqY3 = c48026MsJ.A02;
            c47923MqY = c47923MqY3;
            c46133LrnA052.A2P(c47923MqY3);
            c46133LrnA052.A2A("password_field");
            c46133LrnA052.A2O(2132030083);
            c46133LrnA052.A01.A00 = 6;
            c46133LrnA052.A1s(anonymousClass277, fA026);
            c46133LrnA052.A1s(anonymousClass2772, 0.0f);
            c46133LrnA052.A1t(anonymousClass2773, 0.0f);
            c46133LrnA052.A01.A06 = null;
            c1ge = C1GE.A03;
            cls = Ls9.class;
            str = "AccountRegSoftmatchLoginComponent";
            c46133LrnA052.A01.A02 = c41681s6.A0E(cls, "AccountRegSoftmatchLoginComponent", 1196116736);
            c46133LrnA052.A01.A01 = c41681s6.A0E(cls, "AccountRegSoftmatchLoginComponent", 96515278);
            c46133LrnA052.A1l(c41681s6.A0E(cls, "AccountRegSoftmatchLoginComponent", 1439388882));
            c26uA012.A2P(C46133Lrn.A06(c46133LrnA052));
            float fA027 = AbstractC165607oQ.A02(enumC45451zD);
            if (TextUtils.isEmpty(str2)) {
                c1gbA0L = C26D.A01(c41681s6, null, 0).A00;
            } else {
                C2HE c2heA0c4 = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
                c2heA0c4.A28("android.view.View");
                c2heA0c4.A2q(str2);
                c2heA0c4.A1s(anonymousClass277, 0.0f);
                c2heA0c4.A1s(anonymousClass2772, fA027);
                c1gbA0L = AbstractC44815L6u.A0L(c2heA0c4);
            }
            c26uA012.A2P(c1gbA0L);
        }
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        float f2 = iA00;
        AbstractC22352AkD.A1G(C26D.A01(c41681s6, null, 0), c26uA013);
        C18O.A13(c26uA013, enumC45451zD4, anonymousClass2773);
        AbstractC44815L6u.A1H(c26uA01, c26uA013.A00, c41681s6);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        int i4 = 2132017844;
        float fA028 = AbstractC165607oQ.A02(enumC45451zD);
        if (i3 == 0) {
            i4 = 2132024861;
            fA028 = AbstractC165607oQ.A02(enumC45451zD3);
        }
        BZL bzlA0I = AbstractC44815L6u.A0I(fbUserSession, c41681s6);
        bzlA0I.A2P(i4);
        if (!AbstractC44814L6t.A1Y(c47923MqY.A00)) {
            z = z2 ? false : true;
        }
        bzlA0I.A01.A06 = z;
        bzlA0I.A2A("login_button");
        bzlA0I.A1s(anonymousClass277, fA028);
        Class<Ls9> cls2 = cls;
        String str4 = str;
        AbstractC44812L6r.A1P(c26uA014, c41681s6.A06(c1ge, cls2, str4, null, -855949748), bzlA0I);
        float fA029 = AbstractC165607oQ.A02(enumC45451zD);
        if (i3 != 0) {
            c1gbA2N2 = C26D.A01(c41681s6, null, 0).A00;
        } else {
            BZL bzlA05 = C25456Bwu.A05(c41681s6);
            bzlA05.A2Q(fbUserSession);
            bzlA05.A2R(EnumC46575MGc.SECONDARY);
            bzlA05.A2P(2132017847);
            bzlA05.A1s(anonymousClass277, fA029);
            bzlA05.A1a(c41681s6.A06(c1ge, cls2, str4, null, 316148272));
            c1gbA2N2 = bzlA05.A2N();
        }
        c26uA014.A2P(c1gbA2N2);
        BZL bzlA0J = AbstractC44815L6u.A0J(fbUserSession, c41681s6);
        bzlA0J.A2P(2132017807);
        bzlA0J.A2A("forgot_password_button");
        bzlA0J.A1s(anonymousClass277, f2);
        bzlA0J.A1s(anonymousClass2772, f);
        AbstractC44812L6r.A1P(c26uA014, c41681s6.A06(c1ge, cls2, str4, null, 1415173789), bzlA0J);
        AbstractC22352AkD.A1G(c26uA014, c26uA01);
        return AbstractC44814L6t.A0P(c26uA01, c22826AsKA0O);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        View viewA00;
        C41681s6 c41681s6;
        FragmentActivity activity;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -952092468:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                c41681s6 = c1gf.A00;
                Ls9 ls9 = (Ls9) c4aq;
                C48026MsJ c48026MsJ = ls9.A03;
                C47733MnI c47733MnI = ls9.A02;
                boolean z2 = !c48026MsJ.A00;
                c48026MsJ.A00 = z2;
                if (c47733MnI != null) {
                    ((AccountLoginSegueRegSoftMatchLogin) ((AbstractC44967LEr) c47733MnI.A00).A02).A0B = z2;
                    break;
                }
                break;
            case -855949748:
                C47733MnI c47733MnI2 = ((Ls9) c89744Gn.A00.A01).A02;
                if (c47733MnI2 != null) {
                    C46190Lt0 c46190Lt0 = c47733MnI2.A00;
                    AccountLoginSegueRegSoftMatchLogin accountLoginSegueRegSoftMatchLogin = (AccountLoginSegueRegSoftMatchLogin) ((AbstractC44967LEr) c46190Lt0).A02;
                    C46190Lt0.A03(c46190Lt0, accountLoginSegueRegSoftMatchLogin.A01.A01, accountLoginSegueRegSoftMatchLogin.A08);
                    return null;
                }
                return null;
            case 96515278:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                int i = ((JRT) obj).A00;
                C47733MnI c47733MnI3 = ((Ls9) c4aq2).A02;
                if (c47733MnI3 == null || i != 6) {
                    z = false;
                } else {
                    C46190Lt0 c46190Lt02 = c47733MnI3.A00;
                    AccountLoginSegueRegSoftMatchLogin accountLoginSegueRegSoftMatchLogin2 = (AccountLoginSegueRegSoftMatchLogin) ((AbstractC44967LEr) c46190Lt02).A02;
                    C46190Lt0.A03(c46190Lt02, accountLoginSegueRegSoftMatchLogin2.A01.A01, accountLoginSegueRegSoftMatchLogin2.A08);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 316148272:
                C47733MnI c47733MnI4 = ((Ls9) c89744Gn.A00.A01).A02;
                if (c47733MnI4 != null && (activity = c47733MnI4.A00.getActivity()) != null) {
                    activity.onBackPressed();
                    return null;
                }
                return null;
            case 1196116736:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf2.A01;
                c41681s6 = c1gf2.A00;
                String str = ((C47744MnT) obj).A00;
                C47733MnI c47733MnI5 = ((Ls9) c4aq3).A02;
                if (c47733MnI5 != null) {
                    String strTrim = str.trim();
                    C46190Lt0 c46190Lt03 = c47733MnI5.A00;
                    ((AccountLoginSegueRegSoftMatchLogin) ((AbstractC44967LEr) c46190Lt03).A02).A08 = strTrim;
                    if (c46190Lt03.A04) {
                        c46190Lt03.A04 = false;
                        c46190Lt03.A1d();
                        break;
                    }
                }
                break;
            case 1415173789:
                C47733MnI c47733MnI6 = ((Ls9) c89744Gn.A00.A01).A02;
                if (c47733MnI6 != null) {
                    C46190Lt0 c46190Lt04 = c47733MnI6.A00;
                    c46190Lt04.A1a();
                    c46190Lt04.A1b(EnumC46585MGs.A0L);
                    return null;
                }
                return null;
            case 1439388882:
                C47733MnI c47733MnI7 = ((Ls9) c89744Gn.A00.A01).A02;
                if (c47733MnI7 != null) {
                    C46190Lt0 c46190Lt05 = c47733MnI7.A00;
                    LithoView lithoView = ((AbstractC46195Lt5) c46190Lt05).A00;
                    if (lithoView != null && (viewA00 = JD8.A00(lithoView, "password_field_tag")) != null) {
                        viewA00.requestFocus();
                        c46190Lt05.getContext();
                        AbstractC1072652a.A02(viewA00);
                        return null;
                    }
                }
                return null;
            default:
                return null;
        }
        if (c41681s6.A02 != null) {
            c41681s6.A0T(AbstractC22359AkK.A0N(), "updateState:AccountRegSoftmatchLoginComponent.increaseUiVersion");
            return null;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C46163LsY();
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
        return new Object[]{this.A06, this.A01, Boolean.valueOf(this.A08), this.A07, this.A02, this.A04, this.A00, this.A05, C18N.A0g(), this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
