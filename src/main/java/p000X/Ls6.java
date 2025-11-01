package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* loaded from: classes9.dex */
public final class Ls6 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public long A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public long A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44205Ksn A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C47726MnB A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C47738MnN A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC48665NFq A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0A;

    public Ls6() {
        super("AccountRecPinRootComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        FbUserSession fbUserSession = this.A04;
        AbstractC48665NFq abstractC48665NFq = this.A07;
        C47738MnN c47738MnN = this.A06;
        String str = this.A09;
        MigColorScheme migColorScheme = this.A08;
        InterfaceC44205Ksn interfaceC44205Ksn = this.A03;
        long j = this.A02;
        long j2 = this.A01;
        int i3 = this.A00;
        int size = View.MeasureSpec.getSize(i2);
        C22826AsK c22826AsKA0O = AbstractC44814L6t.A0O(interfaceC44205Ksn, c41681s6);
        int iA02 = AbstractC22353AkE.A02();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        AnonymousClass277 anonymousClass277A0V = AbstractC44815L6u.A0V(c26uA01, EnumC45451zD.A06, anonymousClass277, size);
        C46134Lro c46134LroA07 = C46134Lro.A07(fbUserSession, c41681s6, abstractC48665NFq);
        c46134LroA07.A2P(2132017827);
        c26uA01.A2P(c46134LroA07.A2N());
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(false);
        c2heA05.A2Q();
        c2heA05.A2h(2132017825);
        c2heA05.A2c();
        c2heA05.A2V();
        c2heA05.A2p(migColorScheme);
        AbstractC165607oQ.A1L(c26uA012, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        c2heA052.A2v(false);
        c2heA052.A2Q();
        AbstractC22358AkJ.A1R(c2heA052, C18O.A0f(c41681s6.A0C, str, 2132017826));
        c2heA052.A2p(migColorScheme);
        AbstractC22355AkG.A1C(c26uA012, c26uA01, c2heA052.A2N());
        float fA02 = AbstractC165607oQ.A02(EnumC45451zD.A03);
        float f = iA02;
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        C38384IJh c38384IJhA05 = IV2.A05(c41681s6);
        c38384IJhA05.A2P(fbUserSession);
        c38384IJhA05.A2A("pin_filed");
        String str2 = c47738MnN.A00;
        IV2 iv2 = c38384IJhA05.A01;
        iv2.A04 = str2;
        iv2.A05 = "pin_field";
        C89744Gn c89744GnA0E = c41681s6.A0E(Ls6.class, "AccountRecPinRootComponent", 677066169);
        IV2 iv22 = c38384IJhA05.A01;
        iv22.A02 = c89744GnA0E;
        iv22.A00 = i3;
        c38384IJhA05.A2Q(migColorScheme);
        c26uA013.A2P(c38384IJhA05.A2N());
        c26uA013.A2U();
        c26uA013.A1s(anonymousClass277, fA02);
        c26uA013.A1s(anonymousClass277A0V, f);
        AbstractC44815L6u.A1H(c26uA01, c26uA013.A00, c41681s6);
        LrZ lrZA05 = C46153LsO.A05(c41681s6);
        lrZA05.A2A("resend_button");
        C46153LsO c46153LsO = lrZA05.A01;
        c46153LsO.A01 = j;
        c46153LsO.A00 = j2;
        C41731sB c41731sB = ((AbstractC88894Cm) lrZA05).A02;
        c46153LsO.A05 = c41731sB.A0C(2132017845);
        lrZA05.A02.set(2);
        lrZA05.A01.A04 = c41731sB.A0C(2132017851);
        lrZA05.A02.set(0);
        lrZA05.A01.A02 = c41681s6.A0E(Ls6.class, "AccountRecPinRootComponent", -417937898);
        lrZA05.A1s(anonymousClass277, f);
        lrZA05.A1s(anonymousClass277A0V, 0.0f);
        lrZA05.A01.A03 = migColorScheme;
        BitSet bitSet = lrZA05.A02;
        bitSet.set(1);
        AbstractC88894Cm.A03(bitSet, lrZA05.A03);
        lrZA05.A0D();
        c26uA01.A2P(lrZA05.A01);
        c22826AsKA0O.A2R(c26uA01.A00);
        c22826AsKA0O.A1l(c41681s6.A0E(Ls6.class, "AccountRecPinRootComponent", 1214470254));
        return c22826AsKA0O.A2N();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -417937898:
            case 1998236502:
                C47726MnB c47726MnB = ((Ls6) c89744Gn.A00.A01).A05;
                if (c47726MnB != null) {
                    LtI ltI = c47726MnB.A00;
                    ltI.A1e("action_recovery_resend_code");
                    LtI.A04(ltI, EnumC46611MHt.A2f);
                    return null;
                }
                return null;
            case 677066169:
                C4AQ c4aq = c89744Gn.A00.A01;
                String str = ((C47745MnU) obj).A00;
                Ls6 ls6 = (Ls6) c4aq;
                C47738MnN c47738MnN = ls6.A06;
                C47726MnB c47726MnB2 = ls6.A05;
                c47738MnN.A00 = str;
                if (c47726MnB2 != null) {
                    LtI ltI2 = c47726MnB2.A00;
                    ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltI2).A02).A05 = str;
                    LtI.A03(ltI2);
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, this.A09, Long.valueOf(this.A01), Long.valueOf(this.A02), this.A04, this.A05, this.A07, this.A0A, this.A03, Integer.valueOf(this.A00), this.A06};
    }
}
