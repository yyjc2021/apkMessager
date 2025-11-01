package p000X;

import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecPassword;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes9.dex */
public final class LsB extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44205Ksn A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public My0 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC48665NFq A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public LsB() {
        super("AccountLoginRecPasswordRootComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C46165Lsa c46165Lsa = (C46165Lsa) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A04;
        AbstractC48665NFq abstractC48665NFq = this.A03;
        InterfaceC44205Ksn interfaceC44205Ksn = this.A00;
        boolean z = this.A06;
        C47923MqY c47923MqY = c46165Lsa.A01;
        int size = View.MeasureSpec.getSize(i2);
        c47923MqY.A01 = false;
        C22826AsK c22826AsKA0O = AbstractC44814L6t.A0O(interfaceC44205Ksn, c41681s6);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        AnonymousClass277 anonymousClass277A0V = AbstractC44815L6u.A0V(c26uA01, EnumC45451zD.A06, anonymousClass277, size);
        C46134Lro c46134LroA07 = C46134Lro.A07(fbUserSession, c41681s6, abstractC48665NFq);
        c46134LroA07.A2P(2132017823);
        C46132Lrm c46132LrmA06 = C46134Lro.A06(fbUserSession, c26uA01, c41681s6, abstractC48665NFq, c46134LroA07);
        c46132LrmA06.A2O(2132017822);
        C46132Lrm.A06(c26uA01, c46132LrmA06);
        C46133Lrn c46133LrnA05 = C46157LsS.A05(c41681s6);
        c46133LrnA05.A2A("password_field");
        c46133LrnA05.A2P(c47923MqY);
        c46133LrnA05.A2O(2132030083);
        c46133LrnA05.A01.A07 = false;
        C25456Bwu c25456BwuA2N = null;
        c46133LrnA05.A01.A02 = c41681s6.A0E(LsB.class, "AccountLoginRecPasswordRootComponent", 1196116736);
        c46133LrnA05.A01.A01 = c41681s6.A0E(LsA.class, "AccountLoginRecSearchRootComponent", 96515278);
        c26uA01.A2P(C46133Lrn.A06(c46133LrnA05));
        c26uA01.A2P(z ? null : AbstractC36436HSr.A0h(c41681s6, null, 0).A00);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        float fA02 = AbstractC165607oQ.A02(enumC45451zD);
        BZL bzlA0I = AbstractC44815L6u.A0I(fbUserSession, c41681s6);
        bzlA0I.A2P(z ? 2132017828 : 2132017846);
        bzlA0I.A01.A06 = !TextUtils.isEmpty(c47923MqY.A00);
        bzlA0I.A2A("continue_button");
        bzlA0I.A1s(anonymousClass277, fA02);
        bzlA0I.A1s(anonymousClass277A0V, 0.0f);
        AbstractC44812L6r.A1P(c26uA01, c41681s6.A0E(LsB.class, "AccountLoginRecPasswordRootComponent", -670330384), bzlA0I);
        c26uA01.A2P(z ? AbstractC36436HSr.A0h(c41681s6, null, 0).A00 : null);
        if (z) {
            float fA022 = AbstractC165607oQ.A02(enumC45451zD);
            BZL bzlA05 = C25456Bwu.A05(c41681s6);
            bzlA05.A2Q(fbUserSession);
            bzlA05.A01.A03 = migColorScheme;
            bzlA05.A2R(EnumC46575MGc.FLAT);
            bzlA05.A2P(2132017841);
            bzlA05.A1s(anonymousClass277, fA022);
            bzlA05.A1s(anonymousClass277A0V, 0.0f);
            AbstractC22354AkF.A1H(bzlA05, c41681s6, LsB.class, "AccountLoginRecPasswordRootComponent", -1700898152);
            c25456BwuA2N = bzlA05.A2N();
        }
        c26uA01.A2P(c25456BwuA2N);
        return AbstractC44814L6t.A0P(c26uA01, c22826AsKA0O);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        switch (c89744Gn.A01) {
            case -1700898152:
                My0 my0 = ((LsB) c89744Gn.A00.A01).A02;
                if (my0 != null) {
                    C46204LtE c46204LtE = my0.A00;
                    c46204LtE.A1a();
                    AccountLoginSegueBase accountLoginSegueBase = ((AbstractC44967LEr) c46204LtE).A02;
                    ((AccountLoginSegueRecPassword) accountLoginSegueBase).A00 = ((AccountLoginSegueRecBaseData) accountLoginSegueBase).A05;
                    ((AbstractC46186Lsw) c46204LtE).A00.A05(C18N.A0G(), "action_recovery_skip_update_password", 0);
                    c46204LtE.A1b(EnumC46585MGs.A06);
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -670330384:
                My0 my02 = ((LsB) c89744Gn.A00.A01).A02;
                if (my02 != null) {
                    my02.A00();
                    return null;
                }
                return null;
            case 96515278:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                int i = ((JRT) obj).A00;
                C46165Lsa c46165Lsa = (C46165Lsa) AbstractC165617oR.A0K(c41681s6);
                My0 my03 = ((LsB) c4aq).A02;
                C47923MqY c47923MqY = c46165Lsa.A01;
                if (my03 == null || i != 6 || AbstractC44814L6t.A1Y(c47923MqY.A00)) {
                    z = false;
                } else {
                    my03.A00();
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1196116736:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                String str = ((C47744MnT) obj).A00;
                My0 my04 = ((LsB) c4aq2).A02;
                if (my04 != null) {
                    ((AccountLoginSegueRecPassword) ((AbstractC44967LEr) my04.A00).A02).A00 = str.trim();
                }
                if (c41681s62.A02 != null) {
                    c41681s62.A0T(AbstractC22359AkK.A0N(), "updateState:AccountLoginRecPasswordRootComponent.increaseUiVersion");
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C46165Lsa();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C46165Lsa c46165Lsa = (C46165Lsa) abstractC64162vT;
        String str = this.A05;
        C47923MqY c47923MqY = new C47923MqY();
        if (str == null) {
            str = "";
        }
        c47923MqY.A00 = str;
        c46165Lsa.A01 = c47923MqY;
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
        return new Object[]{this.A04, this.A01, this.A05, this.A02, this.A03, this.A00, C18N.A0g(), Boolean.valueOf(this.A06)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
