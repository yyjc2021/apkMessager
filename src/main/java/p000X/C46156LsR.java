package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.LsR, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46156LsR extends AbstractC63432tz {
    public static final CallerContext A06 = CallerContext.A0B("AccountLoginRecSelectMethodRootComponentSpec");
    public static final MigColorScheme A07 = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44205Ksn A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AccountCandidateModel A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C47730MnF A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC48665NFq A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    public C46156LsR() {
        super("AccountLoginRecSelectMethodRootComponent");
        this.A05 = A07;
    }

    public static C2H9 A05(C41681s6 c41681s6, MigColorScheme migColorScheme, List list) {
        StringBuilder sbA0o = AnonymousClass001.A0o(C18N.A0w(list, 0));
        if (list.size() > 1) {
            sbA0o.append("\n");
            sbA0o.append(C18N.A0w(list, 1));
        }
        C2HE c2heA0c = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
        c2heA0c.A2q(sbA0o.toString());
        c2heA0c.A2W();
        c2heA0c.A2V();
        return c2heA0c.A2N();
    }

    public static void A06(C41681s6 c41681s6, int i) {
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22360AkL.A0S(Integer.valueOf(i)), "updateState:AccountLoginRecSelectMethodRootComponent.setSelectedRecoveryType");
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        AnonymousClass273 anonymousClass273A05;
        AnonymousClass273 anonymousClass273A052;
        C46206LtG c46206LtG;
        EnumC46611MHt enumC46611MHt;
        C46162LsX c46162LsX = (C46162LsX) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A02;
        AbstractC48665NFq abstractC48665NFq = this.A04;
        AccountCandidateModel accountCandidateModel = this.A01;
        InterfaceC44205Ksn interfaceC44205Ksn = this.A00;
        MigColorScheme migColorScheme = this.A05;
        C47730MnF c47730MnF = this.A03;
        int i3 = c46162LsX.A00;
        AbstractC272018e.A05(131282);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 == 0) {
            if (!accountCandidateModel.A02().isEmpty()) {
                A06(c41681s6, 1);
                if (c47730MnF != null) {
                    c46206LtG = c47730MnF.A00;
                    ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46206LtG).A02).A00 = 1;
                    enumC46611MHt = EnumC46611MHt.A2a;
                    C46206LtG.A03(c46206LtG, enumC46611MHt);
                }
            } else if (!accountCandidateModel.A00().isEmpty()) {
                A06(c41681s6, 2);
                if (c47730MnF != null) {
                    c46206LtG = c47730MnF.A00;
                    ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46206LtG).A02).A00 = 2;
                    enumC46611MHt = EnumC46611MHt.A2Z;
                    C46206LtG.A03(c46206LtG, enumC46611MHt);
                }
            }
        }
        C22826AsK c22826AsKA0O = AbstractC44814L6t.A0O(interfaceC44205Ksn, c41681s6);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        int iA00 = enumC45451zD.A00();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        AnonymousClass277 anonymousClass277A0V = AbstractC44815L6u.A0V(c26uA01, enumC45451zD2, anonymousClass277, size);
        C46134Lro c46134LroA07 = C46134Lro.A07(fbUserSession, c41681s6, abstractC48665NFq);
        c46134LroA07.A2P(2132017816);
        c26uA01.A2P(c46134LroA07.A2N());
        AnonymousClass273 anonymousClass273A053 = AnonymousClass271.A05(c41681s6);
        anonymousClass273A053.A0q(100.0f);
        AbstractC165617oR.A1J(anonymousClass273A053, enumC45451zD2, anonymousClass277A0V);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A2V();
        c26uA012.A0a(40.0f);
        c26uA012.A0p(40.0f);
        C53E c53eA06 = C53C.A06(c41681s6);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        Context context = c41681s6.A0C;
        ((HTF) c53gA0E).A05 = C53U.A00(AbstractC36438HSt.A05(context) * 40.0f);
        c53eA06.A2R(new C53F(c53gA0E));
        String str = accountCandidateModel.profilePictureUri;
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2P(uriA04);
        c53eA06.A2T(A06);
        c53eA06.A0D();
        AbstractC44814L6t.A1F(c26uA012, c53eA06.A00, anonymousClass273A053);
        float f = iA00;
        C2HE c2heA0c = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
        c2heA0c.A2w(new Object[]{accountCandidateModel.name}, 2132017815);
        c2heA0c.A2c();
        c2heA0c.A2V();
        c2heA0c.A1s(AnonymousClass277.LEFT, f);
        c2heA0c.A2Q();
        AbstractC22355AkG.A1O(anonymousClass273A053, c2heA0c);
        c26uA01.A2P(anonymousClass273A053.A00);
        if (accountCandidateModel.A02().isEmpty()) {
            anonymousClass273A05 = AnonymousClass271.A05(c41681s6);
        } else {
            C89744Gn c89744GnA0E = c41681s6.A0E(C46156LsR.class, "AccountLoginRecSelectMethodRootComponent", 1469135926);
            ImmutableList immutableListA02 = accountCandidateModel.A02();
            String string = context.getString(2132017840);
            String strA0f = C18O.A0f(context, string, i3 == 1 ? 2132017819 : 2132017820);
            int i4 = C01892.mig_radio_btn_off;
            if (i3 == 1) {
                i4 = C01892.mig_radio_btn_on;
            }
            anonymousClass273A05 = AnonymousClass271.A05(c41681s6);
            anonymousClass273A05.A0q(100.0f);
            anonymousClass273A05.A0g(70.0f);
            anonymousClass273A05.A1s(anonymousClass277, 0.0f);
            anonymousClass273A05.A1s(anonymousClass277A0V, 0.0f);
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            c26uA013.A2V();
            c26uA013.A0b(100.0f);
            AbstractC165617oR.A1J(c26uA013, enumC45451zD, AnonymousClass277.RIGHT);
            C2GG c2ggA0E = AbstractC44815L6u.A0E(c41681s6, i4);
            c2ggA0E.A0Z(0.0f);
            c2ggA0E.A0D();
            AbstractC44814L6t.A1F(c26uA013, c2ggA0E.A00, anonymousClass273A05);
            C26u c26uA014 = C26D.A01(c41681s6, null, 0);
            c26uA014.A2V();
            c26uA014.A2V();
            c26uA014.A0b(100.0f);
            C2HE c2heA0c2 = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
            c2heA0c2.A2q(string);
            c2heA0c2.A2c();
            c2heA0c2.A2U();
            AbstractC165607oQ.A1L(c26uA014, c2heA0c2);
            AbstractC44814L6t.A1F(c26uA014, A05(c41681s6, migColorScheme, immutableListA02), anonymousClass273A05);
            anonymousClass273A05.A1a(c89744GnA0E);
            anonymousClass273A05.A2A("sms_item");
            anonymousClass273A05.A2L(strA0f);
            anonymousClass273A05.A1Q(AbstractC50172Iv.A00(migColorScheme.AbE()));
        }
        c26uA01.A2P(anonymousClass273A05.A00);
        if (accountCandidateModel.A00().isEmpty()) {
            anonymousClass273A052 = AnonymousClass271.A05(c41681s6);
        } else {
            C89744Gn c89744GnA0E2 = c41681s6.A0E(C46156LsR.class, "AccountLoginRecSelectMethodRootComponent", 1089119481);
            ImmutableList immutableListA00 = accountCandidateModel.A00();
            String string2 = context.getString(2132017839);
            String strA0f2 = C18O.A0f(context, string2, i3 == 2 ? 2132017819 : 2132017820);
            int i5 = C01892.mig_radio_btn_off;
            if (i3 == 2) {
                i5 = C01892.mig_radio_btn_on;
            }
            anonymousClass273A052 = AnonymousClass271.A05(c41681s6);
            anonymousClass273A052.A0q(100.0f);
            anonymousClass273A052.A0g(70.0f);
            anonymousClass273A052.A1s(anonymousClass277, 0.0f);
            anonymousClass273A052.A1s(anonymousClass277A0V, 0.0f);
            C26u c26uA015 = C26D.A01(c41681s6, null, 0);
            c26uA015.A2V();
            c26uA015.A0b(100.0f);
            AbstractC165617oR.A1J(c26uA015, enumC45451zD, AnonymousClass277.RIGHT);
            C2GG c2ggA0E2 = AbstractC44815L6u.A0E(c41681s6, i5);
            c2ggA0E2.A0Z(0.0f);
            c2ggA0E2.A0D();
            AbstractC44814L6t.A1F(c26uA015, c2ggA0E2.A00, anonymousClass273A052);
            C26u c26uA016 = C26D.A01(c41681s6, null, 0);
            c26uA016.A2V();
            c26uA016.A2V();
            c26uA016.A0b(100.0f);
            C2HE c2heA0c3 = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
            c2heA0c3.A2q(string2);
            c2heA0c3.A2c();
            c2heA0c3.A2U();
            AbstractC165607oQ.A1L(c26uA016, c2heA0c3);
            AbstractC44814L6t.A1F(c26uA016, A05(c41681s6, migColorScheme, immutableListA00), anonymousClass273A052);
            anonymousClass273A052.A1a(c89744GnA0E2);
            anonymousClass273A052.A2A("email_item");
            anonymousClass273A052.A2L(strA0f2);
            anonymousClass273A052.A1Q(AbstractC50172Iv.A00(migColorScheme.AbE()));
        }
        AbstractC44815L6u.A1H(c26uA01, anonymousClass273A052.A00, c41681s6);
        BZL bzlA0I = AbstractC44815L6u.A0I(fbUserSession, c41681s6);
        bzlA0I.A2P(2132017846);
        bzlA0I.A2A("continue_button");
        bzlA0I.A1s(anonymousClass277, f);
        bzlA0I.A1s(anonymousClass277A0V, 0.0f);
        AbstractC44812L6r.A1P(c26uA01, c41681s6.A0E(C46156LsR.class, "AccountLoginRecSelectMethodRootComponent", -670330384), bzlA0I);
        return AbstractC44814L6t.A0P(c26uA01, c22826AsKA0O);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -670330384:
                C47730MnF c47730MnF = ((C46156LsR) c89744Gn.A00.A01).A03;
                if (c47730MnF != null) {
                    C46206LtG c46206LtG = c47730MnF.A00;
                    C0M4 c0m4 = c46206LtG.A01;
                    AbstractC44815L6u.A1F(c0m4, C18N.A0V(c0m4), 725096125);
                    c46206LtG.A1e("action_recovery_send_code");
                    C46206LtG.A03(c46206LtG, EnumC46611MHt.A2W);
                    return null;
                }
                return null;
            case 1089119481:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C46162LsX c46162LsX = (C46162LsX) c41681s6.A0J(AbstractC165617oR.A0K(c41681s6));
                C47730MnF c47730MnF2 = ((C46156LsR) c4aq).A03;
                if (c46162LsX.A00 != 2) {
                    if (c47730MnF2 != null) {
                        C46206LtG c46206LtG2 = c47730MnF2.A00;
                        ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46206LtG2).A02).A00 = 2;
                        C46206LtG.A03(c46206LtG2, EnumC46611MHt.A2Z);
                    }
                    A06(c41681s6, 2);
                    return null;
                }
                return null;
            case 1469135926:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                C46162LsX c46162LsX2 = (C46162LsX) c41681s62.A0J(AbstractC165617oR.A0K(c41681s62));
                C47730MnF c47730MnF3 = ((C46156LsR) c4aq2).A03;
                if (c46162LsX2.A00 != 1) {
                    if (c47730MnF3 != null) {
                        C46206LtG c46206LtG3 = c47730MnF3.A00;
                        ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46206LtG3).A02).A00 = 1;
                        C46206LtG.A03(c46206LtG3, EnumC46611MHt.A2a);
                    }
                    if (c41681s62.A02 != null) {
                        c41681s62.A0T(AbstractC22360AkL.A0S(1), "updateState:AccountLoginRecSelectMethodRootComponent.setSelectedRecoveryType");
                        return null;
                    }
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C46162LsX();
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
        return new Object[]{this.A05, this.A02, this.A03, this.A04, this.A01, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
