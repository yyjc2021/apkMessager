package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.neue.nux.NeueNuxActivity;
import com.facebook.messaging.neue.nux.NeueNuxNavigableFragmentController;
import com.facebook.messaging.neue.nux.acctlogin.AccountSSOAutoLoginCardFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LsE extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C47767Mnr A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;
    public static final int A07 = EnumC45451zD.A03.A00();
    public static final int A06 = AbstractC22353AkE.A00();

    public LsE() {
        super("AccountSSOAutoLoginCardComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) throws InterruptedException {
        C47767Mnr c47767Mnr;
        NeueNuxNavigableFragmentController neueNuxNavigableFragmentController;
        int i = c89744Gn.A01;
        if (i == -2112147777) {
            C47767Mnr c47767Mnr2 = ((LsE) c89744Gn.A00.A01).A01;
            if (c47767Mnr2 != null) {
                AccountSSOAutoLoginCardFragment accountSSOAutoLoginCardFragment = c47767Mnr2.A00;
                if (!accountSSOAutoLoginCardFragment.A02) {
                    if (accountSSOAutoLoginCardFragment.A03) {
                        C37931kS c37931kS = (C37931kS) C273418w.A0D(accountSSOAutoLoginCardFragment.A05);
                        if (accountSSOAutoLoginCardFragment.A00 != null) {
                            c37931kS.A07(EnumC46611MHt.A1I);
                        }
                    } else {
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putBoolean("single_sso_auto_login_switch_account", true);
                        ((C30781Pp) C273418w.A0D(accountSSOAutoLoginCardFragment.A09)).A02(accountSSOAutoLoginCardFragment.getContext(), bundleA0G);
                        Bundle bundle = accountSSOAutoLoginCardFragment.mArguments;
                        if (bundle == null || !bundle.getBoolean("is_from_oauth")) {
                            Bundle bundle2 = accountSSOAutoLoginCardFragment.mArguments;
                            if (bundle2 != null && bundle2.getString("user_id") != null) {
                                NPK npkA0b = AbstractC44812L6r.A0b(accountSSOAutoLoginCardFragment.A06);
                                Bundle bundle3 = accountSSOAutoLoginCardFragment.mArguments;
                                C24750yX.A0F(bundle3);
                                EnumC46611MHt enumC46611MHt = bundle3.getBoolean("is_from_multi_sso") ? EnumC46611MHt.A1S : EnumC46611MHt.A2u;
                                Bundle bundle4 = accountSSOAutoLoginCardFragment.mArguments;
                                String string = bundle4 != null ? bundle4.getString("user_id") : null;
                                accountSSOAutoLoginCardFragment.requireContext();
                                FbUserSession fbUserSession = accountSSOAutoLoginCardFragment.A00;
                                if (fbUserSession != null) {
                                    npkA0b.A06(fbUserSession, enumC46611MHt, string);
                                }
                            }
                            accountSSOAutoLoginCardFragment.A04 = true;
                            accountSSOAutoLoginCardFragment.A10();
                            return null;
                        }
                        NPK npkA0b2 = AbstractC44812L6r.A0b(accountSSOAutoLoginCardFragment.A06);
                        if (accountSSOAutoLoginCardFragment.A00 != null) {
                            EnumC46611MHt enumC46611MHt2 = EnumC46611MHt.A1m;
                            Bundle bundle5 = accountSSOAutoLoginCardFragment.mArguments;
                            C24750yX.A0F(bundle5);
                            npkA0b2.A0E(enumC46611MHt2, bundle5.getString("logging_prefix"));
                            accountSSOAutoLoginCardFragment.A04 = true;
                            accountSSOAutoLoginCardFragment.A10();
                            return null;
                        }
                    }
                    C24750yX.A0O("fbUserSession");
                    throw C0RU.createAndThrow();
                }
                AbstractC44812L6r.A0b(accountSSOAutoLoginCardFragment.A06).A09(EnumC46611MHt.A0O);
                AbstractC44810L6p.A15(AbstractC93734aB.A0D(AbstractC93734aB.A0G(AbstractC93724aA.A00(79))), accountSSOAutoLoginCardFragment);
                accountSSOAutoLoginCardFragment.A04 = true;
                accountSSOAutoLoginCardFragment.A10();
                return null;
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 1371937264 && (c47767Mnr = ((LsE) c89744Gn.A00.A01).A01) != null) {
                AccountSSOAutoLoginCardFragment accountSSOAutoLoginCardFragment2 = c47767Mnr.A00;
                if (accountSSOAutoLoginCardFragment2.A02) {
                    AbstractC44812L6r.A0b(accountSSOAutoLoginCardFragment2.A06).A09(EnumC46611MHt.A0Q);
                } else {
                    if (accountSSOAutoLoginCardFragment2.A03) {
                        C37931kS c37931kS2 = (C37931kS) C273418w.A0D(accountSSOAutoLoginCardFragment2.A05);
                        if (accountSSOAutoLoginCardFragment2.A00 != null) {
                            c37931kS2.A07(EnumC46611MHt.A1J);
                        }
                        C24750yX.A0O("fbUserSession");
                        throw C0RU.createAndThrow();
                    }
                    Bundle bundle6 = accountSSOAutoLoginCardFragment2.mArguments;
                    if (bundle6 != null && bundle6.getBoolean("is_from_oauth")) {
                        NPK npkA0b3 = AbstractC44812L6r.A0b(accountSSOAutoLoginCardFragment2.A06);
                        if (accountSSOAutoLoginCardFragment2.A00 != null) {
                            EnumC46611MHt enumC46611MHt3 = EnumC46611MHt.A1n;
                            Bundle bundle7 = accountSSOAutoLoginCardFragment2.mArguments;
                            C24750yX.A0F(bundle7);
                            npkA0b3.A0E(enumC46611MHt3, bundle7.getString("logging_prefix"));
                        }
                        C24750yX.A0O("fbUserSession");
                        throw C0RU.createAndThrow();
                    }
                    Bundle bundle8 = accountSSOAutoLoginCardFragment2.mArguments;
                    if (bundle8 != null && bundle8.getString("user_id") != null) {
                        NPK npkA0b4 = AbstractC44812L6r.A0b(accountSSOAutoLoginCardFragment2.A06);
                        Bundle bundle9 = accountSSOAutoLoginCardFragment2.mArguments;
                        C24750yX.A0F(bundle9);
                        EnumC46611MHt enumC46611MHt4 = bundle9.getBoolean("is_from_multi_sso") ? EnumC46611MHt.A1U : EnumC46611MHt.A2v;
                        Bundle bundle10 = accountSSOAutoLoginCardFragment2.mArguments;
                        String string2 = bundle10 != null ? bundle10.getString("user_id") : null;
                        accountSSOAutoLoginCardFragment2.requireContext();
                        FbUserSession fbUserSession2 = accountSSOAutoLoginCardFragment2.A00;
                        if (fbUserSession2 != null) {
                            npkA0b4.A06(fbUserSession2, enumC46611MHt4, string2);
                        }
                        C24750yX.A0O("fbUserSession");
                        throw C0RU.createAndThrow();
                    }
                }
                accountSSOAutoLoginCardFragment2.A10();
                C47933Mqk c47933Mqk = accountSSOAutoLoginCardFragment2.A01;
                if (c47933Mqk != null) {
                    NeueNuxActivity neueNuxActivity = c47933Mqk.A01;
                    if (NeueNuxActivity.A1D(neueNuxActivity) && (neueNuxNavigableFragmentController = neueNuxActivity.A08) != null) {
                        LSz.A02(c47933Mqk.A00, neueNuxNavigableFragmentController, null);
                        return null;
                    }
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA2N;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        String str = this.A03;
        String str2 = this.A04;
        boolean z = this.A05;
        AnonymousClass273 anonymousClass273A05 = AnonymousClass271.A05(c41681s6);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C26u c26uA0h = AbstractC36436HSr.A0h(c41681s6, null, 0);
        C26u c26uA0h2 = AbstractC36436HSr.A0h(c41681s6, null, 0);
        C28u c28u = C28u.CENTER;
        c26uA0h2.A2R(c28u);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) C18N.A0a(str2));
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C53292Zf c53292Zf = AbstractC53282Ze.A00;
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        C79893nP c79893nP = new C79893nP();
        c79893nP.A00(c28u);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c79893nP.A01(anonymousClass277, 40.0f);
        c26uA0h2.A2P(new C33Q(fbUserSession, null, c79893nP.A00, c53292Zf, enumC53302Zg, enumC53302Zg, enumC53342Zk, enumC53342Zk, migColorScheme, immutableListM411of, immutableListM410of, 0, false, false));
        C2HE c2heA0d = AbstractC44812L6r.A0d(c41681s6, migColorScheme);
        c2heA0d.A2w(new Object[]{str}, z ? 2132017814 : 2132017859);
        c2heA0d.A2U();
        c2heA0d.A2Y();
        c2heA0d.A2D(true);
        c2heA0d.A2g(2);
        c2heA0d.A0u(C46158LsT.A0D);
        c2heA0d.A1s(anonymousClass277, 30.0f);
        c2heA0d.A0r(20.0f);
        c2heA0d.A2Q();
        c2heA0d.A2D(true);
        AbstractC165607oQ.A1L(c26uA0h2, c2heA0d);
        if (z) {
            C2HE c2heA0c = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
            c2heA0c.A2h(2132017813);
            c2heA0c.A2U();
            c2heA0c.A2c();
            c2heA0c.A0u(C46158LsT.A0B);
            c2heA0c.A0r(10.0f);
            c2heA0c.A2Q();
            c1gbA2N = c2heA0c.A2N();
        } else {
            c1gbA2N = AnonymousClass271.A05(c41681s6).A00;
        }
        AbstractC22355AkG.A1C(c26uA0h2, c26uA0h, c1gbA2N);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        float f = C46158LsT.A0B;
        BZL bzlA05 = C25456Bwu.A05(c41681s6);
        bzlA05.A2Q(fbUserSession);
        C25456Bwu c25456Bwu = bzlA05.A01;
        c25456Bwu.A03 = migColorScheme;
        bzlA05.A2R(EnumC46575MGc.PRIMARY);
        c25456Bwu.A00 = 2132017857;
        c25456Bwu.A05 = str.split(" ")[0];
        bzlA05.A1s(anonymousClass277, 30.0f);
        bzlA05.A0r(f);
        AbstractC44812L6r.A1P(c26uA012, c41681s6.A0E(LsE.class, "AccountSSOAutoLoginCardComponent", 1371937264), bzlA05);
        BZL bzlA052 = C25456Bwu.A05(c41681s6);
        bzlA052.A2Q(fbUserSession);
        bzlA052.A01.A03 = migColorScheme;
        bzlA052.A2R(EnumC46575MGc.SECONDARY);
        bzlA052.A2P(2132017858);
        AbstractC44812L6r.A1P(c26uA012, c41681s6.A0E(LsE.class, "AccountSSOAutoLoginCardComponent", -2112147777), bzlA052);
        AbstractC22352AkD.A1G(c26uA012, c26uA0h);
        AbstractC22352AkD.A1G(c26uA0h, c26uA01);
        c26uA01.A1Q(AbstractC50172Iv.A05(C0CS.A00(c41681s6.A0C, 24.0f), migColorScheme.AlR()));
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.ALL;
        c26uA01.A1t(anonymousClass2772, A07);
        c26uA01.A1s(anonymousClass2772, A06);
        c26uA01.A0T();
        anonymousClass273A05.A2P(c26uA01.A00);
        return anonymousClass273A05.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A02, this.A00, Boolean.valueOf(this.A05), this.A01, this.A04};
    }
}
