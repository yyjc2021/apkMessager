package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bw1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25401Bw1 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C33788Fvj A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34121dP A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "actionButton")
    public List A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C25401Bw1() {
        super("MigEditTextTitleBar");
        this.A07 = Collections.emptyList();
    }

    public static C24048BYv A05(C41681s6 c41681s6) {
        C25401Bw1 c25401Bw1 = new C25401Bw1();
        C24048BYv c24048BYv = new C24048BYv(c25401Bw1, c41681s6, 0, 0);
        c24048BYv.A03 = AbstractC22356AkH.A1a();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c24048BYv.A02 = bitSetA1D;
        c24048BYv.A01 = c25401Bw1;
        c24048BYv.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24048BYv;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        String str = this.A06;
        String str2 = this.A05;
        EnumC34121dP enumC34121dP = this.A03;
        InterfaceC36401HRb interfaceC36401HRb = this.A04;
        C33788Fvj c33788Fvj = this.A01;
        boolean z = this.A08;
        List list = this.A07;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(migColorScheme, 2);
        if (enumC34121dP == null) {
            enumC34121dP = interfaceC36401HRb == null ? EnumC34121dP.A06 : EnumC34121dP.A02;
        }
        C93994ad c93994adA05 = C93974ab.A05(c41681s6);
        c93994adA05.A2P(fbUserSession);
        c93994adA05.A01.A0G = false;
        c93994adA05.A2R(migColorScheme);
        C25369BvV c25369BvV = new C25369BvV();
        BYN byn = new BYN(c25369BvV, c41681s6, 0, 0);
        String[] strArrA1a = AbstractC22356AkH.A1a();
        byn.A03 = strArrA1a;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        byn.A02 = bitSetA1D;
        byn.A01 = c25369BvV;
        byn.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25369BvV.A00 = fbUserSession;
        bitSetA1D.set(zA0Q ? 1 : 0);
        c25369BvV.A05 = str;
        c25369BvV.A04 = str2;
        c25369BvV.A02 = c33788Fvj;
        c25369BvV.A06 = z;
        c25369BvV.A03 = migColorScheme;
        bitSetA1D.set(0);
        byn.A0K();
        AbstractC88894Cm.A00(bitSetA1D, strArrA1a);
        C25369BvV c25369BvV2 = byn.A01;
        C52052Sj c52052SjNewEventTrigger = c25369BvV2.A01;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(byn.A00, c25369BvV2, 1597260695);
        }
        byn.A01.A01 = c52052SjNewEventTrigger;
        byn.A0D();
        c93994adA05.A2Q(byn.A01);
        c93994adA05.A2W(false);
        c93994adA05.A2S(enumC34121dP);
        c93994adA05.A2T(interfaceC36401HRb);
        c93994adA05.A2V(list);
        return c93994adA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, this.A02, C18N.A0g(), this.A00, this.A05, this.A03, this.A01, Boolean.valueOf(this.A08), this.A06, this.A04};
    }
}
