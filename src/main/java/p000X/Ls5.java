package p000X;

import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueTwoFacAuth;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes9.dex */
public final class Ls5 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44205Ksn A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C47735MnK A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C47741MnQ A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC48665NFq A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A07;

    public Ls5() {
        super("AccountRegTwoFacComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A05;
        AbstractC48665NFq abstractC48665NFq = this.A04;
        C47741MnQ c47741MnQ = this.A03;
        String str = this.A07;
        String str2 = this.A06;
        InterfaceC44205Ksn interfaceC44205Ksn = this.A00;
        int size = View.MeasureSpec.getSize(i2);
        C22826AsK c22826AsKA0O = AbstractC44814L6t.A0O(interfaceC44205Ksn, c41681s6);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        AnonymousClass277 anonymousClass277A0V = AbstractC44815L6u.A0V(c26uA01, enumC45451zD, anonymousClass277, size);
        boolean zIsEmpty = TextUtils.isEmpty(str);
        C46134Lro c46134LroA07 = C46134Lro.A07(fbUserSession, c41681s6, abstractC48665NFq);
        if (zIsEmpty) {
            c46134LroA07.A2P(2132017853);
        } else {
            c46134LroA07.A01.A03 = str;
            c46134LroA07.A02.set(2);
        }
        c26uA01.A2P(c46134LroA07.A2N());
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        C46132Lrm c46132LrmA05 = LsC.A05(c41681s6);
        c46132LrmA05.A01.A00 = fbUserSession;
        c46132LrmA05.A02.set(0);
        c46132LrmA05.A01.A01 = abstractC48665NFq;
        c46132LrmA05.A02.set(1);
        if (zIsEmpty2) {
            c46132LrmA05.A2O(2132017852);
        } else {
            c46132LrmA05.A01.A02 = str2;
            c46132LrmA05.A02.set(2);
        }
        C46132Lrm.A06(c26uA01, c46132LrmA05);
        float fA02 = AbstractC165607oQ.A02(enumC45451zD);
        float fA022 = AbstractC22353AkE.A02();
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C38384IJh c38384IJhA05 = IV2.A05(c41681s6);
        c38384IJhA05.A2P(fbUserSession);
        c38384IJhA05.A2A("pin_filed");
        c38384IJhA05.A01.A04 = c47741MnQ.A00;
        c38384IJhA05.A01.A02 = c41681s6.A0E(Ls5.class, "AccountRegTwoFacComponent", 677066169);
        c38384IJhA05.A2Q(migColorScheme);
        c26uA012.A2P(c38384IJhA05.A2N());
        c26uA012.A2U();
        c26uA012.A1s(anonymousClass277, fA02);
        c26uA012.A1s(anonymousClass277A0V, fA022);
        AbstractC44815L6u.A1H(c26uA01, c26uA012.A00, c41681s6);
        return AbstractC44814L6t.A0P(c26uA01, c22826AsKA0O);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 677066169) {
            C4AQ c4aq = c89744Gn.A00.A01;
            String str = ((C47745MnU) obj).A00;
            Ls5 ls5 = (Ls5) c4aq;
            C47741MnQ c47741MnQ = ls5.A03;
            C47735MnK c47735MnK = ls5.A02;
            c47741MnQ.A00 = str;
            if (c47735MnK != null) {
                C46191Lt1 c46191Lt1 = c47735MnK.A00;
                ((AccountLoginSegueTwoFacAuth) ((AbstractC44967LEr) c46191Lt1).A02).A03 = str;
                C46191Lt1.A03(c46191Lt1);
            }
        }
        return null;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A01, this.A02, this.A04, this.A06, this.A00, this.A03, this.A07};
    }
}
