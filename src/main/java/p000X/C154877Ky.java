package p000X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.7Ky */
/* loaded from: classes4.dex */
public final class C154877Ky extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C135666Xr A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C154877Ky() {
        super("BlockerComposerComponent");
        this.A07 = false;
        this.A08 = true;
    }

    public static final C25458Bww A05(FbUserSession fbUserSession, C41681s6 c41681s6, C89744Gn c89744Gn, MigColorScheme migColorScheme, String str) {
        C24068BZp c24068BZpA05 = C25458Bww.A05(c41681s6);
        c24068BZpA05.A2Q(fbUserSession);
        c24068BZpA05.A0T();
        c24068BZpA05.A2L("");
        c24068BZpA05.A2T(str);
        AbstractC93744aC.A1E(c24068BZpA05, EnumC45451zD.A05);
        c24068BZpA05.A1a(c89744Gn);
        c24068BZpA05.A2R(migColorScheme);
        C25458Bww c25458BwwA2N = c24068BZpA05.A2N();
        C24750yX.A0C(c25458BwwA2N);
        return c25458BwwA2N;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) throws NumberFormatException {
        User user;
        Capabilities capabilities;
        String str;
        Long lA0g;
        User user2;
        User user3;
        String str2;
        Long lA0g2;
        String str3;
        Long lA0g3;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -396433205:
                C135666Xr c135666Xr = ((C154877Ky) c89744Gn.A00.A01).A03;
                C24750yX.A0G(c135666Xr, 1);
                C135656Xq c135656Xq = c135666Xr.A00;
                C135646Xp c135646Xp = c135656Xq.A00;
                if (c135646Xp != null) {
                    FbUserSession fbUserSession = c135656Xq.A04;
                    if (((EDI) c135646Xp).A00 != null) {
                        if (c135646Xp.A08) {
                            c135646Xp.A04 = true;
                            c135646Xp.A03 = "warning_dismissed";
                            User user4 = c135646Xp.A02;
                            C135646Xp.A00(c135646Xp).A00((user4 == null || (str3 = user4.A17) == null || (lA0g3 = AbstractC18180ln.A0g(str3)) == null) ? -1L : lA0g3.longValue(), "dismiss_component", c135646Xp.A0I);
                            C135646Xp.A01(fbUserSession, c135646Xp, ECE.A00(405));
                        }
                        ((C135656Xq) c135646Xp.A04()).A09.A03();
                        return null;
                    }
                }
                return null;
            case 1446261331:
                C135666Xr c135666Xr2 = ((C154877Ky) c89744Gn.A00.A01).A03;
                C24750yX.A0G(c135666Xr2, 1);
                C135646Xp c135646Xp2 = c135666Xr2.A00.A00;
                if (c135646Xp2 != null) {
                    if (c135646Xp2.A07 && c135646Xp2.A08) {
                        User user5 = c135646Xp2.A02;
                        C135646Xp.A00(c135646Xp2).A00((user5 == null || (str2 = user5.A17) == null || (lA0g2 = AbstractC18180ln.A0g(str2)) == null) ? -1L : lA0g2.longValue(), "block_component", c135646Xp2.A0I);
                        if (((EDI) c135646Xp2).A00 != null && (user3 = c135646Xp2.A02) != null) {
                            C135656Xq c135656Xq2 = (C135656Xq) c135646Xp2.A04();
                            MigColorScheme migColorScheme = c135646Xp2.A01;
                            C24750yX.A0G(migColorScheme, 1);
                            C41681s6 c41681s6 = ((LithoView) c135656Xq2.A09.A01()).A0A;
                            C24750yX.A0C(c41681s6);
                            C273418w.A0G(c135656Xq2.A07);
                            C23061AwO c23061AwO = new C23061AwO(C41681s6.A00(c41681s6), migColorScheme);
                            c23061AwO.A0M(2132034705);
                            c23061AwO.A0J(c41681s6.A0Q(2132034704, user3.A0a.displayName));
                            c23061AwO.A0K(true);
                            c23061AwO.A06(new GTJ(user3, c135656Xq2, 4));
                            c23061AwO.A0B(new GUR(user3, c135656Xq2, 19), 2132019730);
                            c23061AwO.A0D(new GUR(user3, c135656Xq2, 20), 2132034703);
                            c23061AwO.A0L().show();
                            return null;
                        }
                    } else if (((EDI) c135646Xp2).A00 != null && (user2 = c135646Xp2.A02) != null) {
                        C135656Xq c135656Xq3 = (C135656Xq) c135646Xp2.A04();
                        ThreadSummary threadSummary = c135646Xp2.A00;
                        C24750yX.A0C(((LithoView) c135656Xq3.A09.A01()).A0A);
                        ((C34424GQq) C273418w.A0D(c135656Xq3.A05)).A07(c135656Xq3.A03, c135656Xq3.A04, threadSummary, FNA.A0g, user2);
                        return null;
                    }
                }
                return null;
            case 1731297249:
                C135666Xr c135666Xr3 = ((C154877Ky) c89744Gn.A00.A01).A03;
                C24750yX.A0G(c135666Xr3, 1);
                C135656Xq c135656Xq4 = c135666Xr3.A00;
                C135646Xp c135646Xp3 = c135656Xq4.A00;
                if (c135646Xp3 != null) {
                    FbUserSession fbUserSession2 = c135656Xq4.A04;
                    if (c135646Xp3.A07 && c135646Xp3.A08) {
                        User user6 = c135646Xp3.A02;
                        C135646Xp.A00(c135646Xp3).A00((user6 == null || (str = user6.A17) == null || (lA0g = AbstractC18180ln.A0g(str)) == null) ? -1L : lA0g.longValue(), "report_component", c135646Xp3.A0I);
                        return null;
                    }
                    if (((EDI) c135646Xp3).A00 != null && (user = c135646Xp3.A02) != null) {
                        C135656Xq c135656Xq5 = (C135656Xq) c135646Xp3.A04();
                        ThreadSummary threadSummary2 = c135646Xp3.A00;
                        Context context = c135656Xq5.A02;
                        C271918d c271918d = new C271918d(context, 65696);
                        AbstractC272018e.A05(100071);
                        if (threadSummary2 == null || ((capabilities = threadSummary2.A13) != null && capabilities.A00(30))) {
                            ThreadKey threadKeyA02 = ((C51S) C273418w.A0D(c135656Xq5.A08)).A02(AbstractC93734aB.A09(user.A17));
                            if (threadKeyA02 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            ((HRJ) c271918d.get()).D9t(c135656Xq5.A03, fbUserSession2, threadKeyA02, threadSummary2, EnumC113315Th.A03);
                            return null;
                        }
                        EnumC113335Tj enumC113335TjA00 = ((C113325Ti) C273318u.A05(context, 67969)).A00(fbUserSession2, threadSummary2, C0RG.A00);
                        if (enumC113335TjA00 != null) {
                            ((HRJ) c271918d.get()).DA0(c135656Xq5.A03, fbUserSession2, enumC113335TjA00, threadSummary2, EnumC113315Th.A03);
                            return null;
                        }
                    }
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c479929i;
        C1GB c479929i2;
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorScheme = this.A04;
        String str = this.A06;
        String str2 = this.A05;
        int i = this.A00;
        int i2 = this.A01;
        boolean z = this.A08;
        boolean z2 = this.A07;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, fbUserSession, migColorScheme, str, str2);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2U();
        c26uA01.A0T();
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(false);
        c2heA05.A2W();
        c2heA05.A2V();
        c2heA05.A2Q();
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC93744aC.A1D(c2heA05, enumC45451zD);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, str.length(), 17);
        c2heA05.A2q(spannableStringBuilder);
        c2heA05.A2H(true);
        c2heA05.A2D(true);
        c2heA05.A2p(migColorScheme);
        c26uA01.A2O(c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        c2heA052.A2v(false);
        c2heA052.A2W();
        c2heA052.A2V();
        c2heA052.A2Q();
        AbstractC93744aC.A1D(c2heA052, enumC45451zD);
        c2heA052.A2q(str2);
        c2heA052.A2H(true);
        c2heA052.A2p(migColorScheme);
        c26uA01.A2O(c2heA052);
        c26uA01.A2P(A05(fbUserSession, c41681s6, c41681s6.A0E(C154877Ky.class, "BlockerComposerComponent", 1446261331), migColorScheme, c41681s6.A0P(i)));
        if (z) {
            c479929i = A05(fbUserSession, c41681s6, c41681s6.A0E(C154877Ky.class, "BlockerComposerComponent", 1731297249), migColorScheme, c41681s6.A0P(i2));
        } else {
            c479929i = new C479929i();
        }
        c26uA01.A2P(c479929i);
        if (z2) {
            c479929i2 = A05(fbUserSession, c41681s6, c41681s6.A0E(C154877Ky.class, "BlockerComposerComponent", -396433205), migColorScheme, c41681s6.A0P(2132019333));
        } else {
            c479929i2 = new C479929i();
        }
        c26uA01.A2P(c479929i2);
        AbstractC93744aC.A1D(c26uA01, EnumC45451zD.A05);
        c26uA01.A11(r0.A00());
        c26uA01.A0l(EnumC45451zD.A04.A00());
        c26uA01.A1T(ViewOutlineProvider.BOUNDS);
        c26uA01.A15(migColorScheme.AeB());
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A06, this.A04, this.A02, this.A03, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Boolean.valueOf(this.A07), Boolean.valueOf(this.A08)};
    }
}
