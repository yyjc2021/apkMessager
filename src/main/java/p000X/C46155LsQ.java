package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$drawable.C01892;
import redex.C$StoreFenceHelper;

/* renamed from: X.LsQ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46155LsQ extends AbstractC63432tz {
    public static final MigColorScheme A05 = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44205Ksn A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C47728MnD A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC48665NFq A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    public C46155LsQ() {
        super("AccountLoginRecSecurityRootComponent");
        this.A04 = A05;
    }

    public static AnonymousClass271 A05(C41681s6 c41681s6, MSF msf, MigColorScheme migColorScheme, int i) {
        C89744Gn c89744GnA0E;
        Context context;
        String string;
        String string2;
        String str;
        C1GB c1gbA2N;
        if (i == 1) {
            c89744GnA0E = c41681s6.A0E(C46155LsQ.class, "AccountLoginRecSecurityRootComponent", -228443111);
            context = c41681s6.A0C;
            string = context.getString(2132017833);
            str = "keep_me_logged_in_item";
            string2 = null;
        } else {
            c89744GnA0E = c41681s6.A0E(C46155LsQ.class, "AccountLoginRecSecurityRootComponent", -1972293012);
            context = c41681s6.A0C;
            string = context.getString(2132017834);
            string2 = context.getString(2132017835);
            str = "log_me_out_item";
        }
        int i2 = msf.A00;
        String strA0f = C18O.A0f(context, string, i2 == i ? 2132017819 : 2132017820);
        int i3 = C01892.mig_radio_btn_off;
        if (i2 == i) {
            i3 = C01892.mig_radio_btn_on;
        }
        AnonymousClass273 anonymousClass273A05 = AnonymousClass271.A05(c41681s6);
        anonymousClass273A05.A0q(100.0f);
        anonymousClass273A05.A0g(65.0f);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2V();
        c26uA01.A0b(100.0f);
        AbstractC165617oR.A1J(c26uA01, EnumC45451zD.A06, AnonymousClass277.RIGHT);
        C2GG c2ggA0E = AbstractC44815L6u.A0E(c41681s6, i3);
        c2ggA0E.A0Z(0.0f);
        c2ggA0E.A0D();
        AbstractC44814L6t.A1F(c26uA01, c2ggA0E.A00, anonymousClass273A05);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A2V();
        c26uA012.A2V();
        c26uA012.A0b(100.0f);
        C2HE c2heA0c = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
        c2heA0c.A2q(string);
        c2heA0c.A2c();
        c2heA0c.A2U();
        AbstractC165607oQ.A1L(c26uA012, c2heA0c);
        if (string2 == null) {
            c1gbA2N = AnonymousClass271.A05(c41681s6).A00;
        } else {
            C2HE c2heA0c2 = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
            c2heA0c2.A2q(string2);
            c2heA0c2.A2W();
            c2heA0c2.A2V();
            c1gbA2N = c2heA0c2.A2N();
        }
        AbstractC44814L6t.A1F(c26uA012, c1gbA2N, anonymousClass273A05);
        anonymousClass273A05.A1a(c89744GnA0E);
        anonymousClass273A05.A2L(strA0f);
        anonymousClass273A05.A2A(str);
        anonymousClass273A05.A1Q(AbstractC50172Iv.A00(msf.A02.AbE()));
        return anonymousClass273A05.A00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C46161LsW c46161LsW = (C46161LsW) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        AbstractC48665NFq abstractC48665NFq = this.A03;
        InterfaceC44205Ksn interfaceC44205Ksn = this.A00;
        MigColorScheme migColorScheme = this.A04;
        C47728MnD c47728MnD = this.A02;
        int i3 = c46161LsW.A00;
        int size = View.MeasureSpec.getSize(i2);
        MSF msf = new MSF();
        msf.A01 = abstractC48665NFq;
        msf.A02 = migColorScheme;
        msf.A00 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (i3 == 0) {
            if (c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC22360AkL.A0S(1), "updateState:AccountLoginRecSecurityRootComponent.setSelectedSecurityType");
            }
            if (c47728MnD != null) {
                C46205LtF c46205LtF = c47728MnD.A00;
                ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46205LtF).A02).A01 = 1;
                C46205LtF.A03(c46205LtF, EnumC46611MHt.A2R);
            }
        }
        C22826AsK c22826AsKA0O = AbstractC44814L6t.A0O(interfaceC44205Ksn, c41681s6);
        AbstractC48665NFq abstractC48665NFq2 = msf.A01;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        AnonymousClass277 anonymousClass277A0V = AbstractC44815L6u.A0V(c26uA01, EnumC45451zD.A06, anonymousClass277, size);
        C46134Lro c46134LroA07 = C46134Lro.A07(fbUserSession, c41681s6, abstractC48665NFq2);
        c46134LroA07.A2P(2132017836);
        C46132Lrm c46132LrmA06 = C46134Lro.A06(fbUserSession, c26uA01, c41681s6, abstractC48665NFq2, c46134LroA07);
        c46132LrmA06.A2O(2132017832);
        C46132Lrm.A06(c26uA01, c46132LrmA06);
        c26uA01.A2P(A05(c41681s6, msf, migColorScheme, 1));
        AbstractC44815L6u.A1H(c26uA01, A05(c41681s6, msf, migColorScheme, 2), c41681s6);
        float fA02 = AbstractC22353AkE.A02();
        BZL bzlA0I = AbstractC44815L6u.A0I(fbUserSession, c41681s6);
        bzlA0I.A2P(2132017846);
        bzlA0I.A2A("continue_button");
        bzlA0I.A1s(anonymousClass277, fA02);
        bzlA0I.A1s(anonymousClass277A0V, 0.0f);
        AbstractC44812L6r.A1P(c26uA01, c41681s6.A0E(C46155LsQ.class, "AccountLoginRecSecurityRootComponent", -670330384), bzlA0I);
        return AbstractC44814L6t.A0P(c26uA01, c22826AsKA0O);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C41681s6 c41681s6;
        int i;
        Object[] objArr;
        switch (c89744Gn.A01) {
            case -1972293012:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                c41681s6 = c1gf.A00;
                C46161LsW c46161LsW = (C46161LsW) c41681s6.A0J(AbstractC165617oR.A0K(c41681s6));
                C47728MnD c47728MnD = ((C46155LsQ) c4aq).A02;
                i = 2;
                if (c46161LsW.A00 != 2) {
                    if (c47728MnD != null) {
                        C46205LtF c46205LtF = c47728MnD.A00;
                        ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46205LtF).A02).A01 = 2;
                        C46205LtF.A03(c46205LtF, EnumC46611MHt.A2S);
                    }
                    if (c41681s6.A02 != null) {
                        objArr = new Object[1];
                        break;
                    }
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -670330384:
                C47728MnD c47728MnD2 = ((C46155LsQ) c89744Gn.A00.A01).A02;
                if (c47728MnD2 != null) {
                    C46205LtF c46205LtF2 = c47728MnD2.A00;
                    C0M4 c0m4 = c46205LtF2.A01;
                    AbstractC44815L6u.A1F(c0m4, C18N.A0V(c0m4), 725091390);
                    c46205LtF2.A1b(EnumC46585MGs.A0J);
                    C46205LtF.A03(c46205LtF2, EnumC46611MHt.A2P);
                    return null;
                }
                return null;
            case -228443111:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                c41681s6 = c1gf2.A00;
                C46161LsW c46161LsW2 = (C46161LsW) c41681s6.A0J(AbstractC165617oR.A0K(c41681s6));
                C47728MnD c47728MnD3 = ((C46155LsQ) c4aq2).A02;
                i = 1;
                if (c46161LsW2.A00 != 1) {
                    if (c47728MnD3 != null) {
                        C46205LtF c46205LtF3 = c47728MnD3.A00;
                        ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46205LtF3).A02).A01 = 1;
                        C46205LtF.A03(c46205LtF3, EnumC46611MHt.A2R);
                    }
                    if (c41681s6.A02 != null) {
                        objArr = new Object[1];
                        break;
                    }
                }
                return null;
            default:
                return null;
        }
        objArr[0] = Integer.valueOf(i);
        c41681s6.A0S(new C52122Sr(objArr, 0), "updateState:AccountLoginRecSecurityRootComponent.setSelectedSecurityType");
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C46161LsW();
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
        return new Object[]{this.A04, this.A01, this.A02, this.A03, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
