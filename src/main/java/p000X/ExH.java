package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ExH extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Fx2 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    public ExH() {
        super("EventReminderPlanSharingHeaderComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -612475342) {
            C4AQ c4aq = c89744Gn.A00.A01;
            String str = ((C27484Cvt) obj).A01;
            Fx2 fx2 = ((ExH) c4aq).A01;
            C24750yX.A0G(fx2, 1);
            fx2.A00.A05 = str;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A03;
        String str2 = this.A04;
        String str3 = this.A02;
        Fx2 fx2 = this.A01;
        C18Q.A0J(0, c41681s6, str, str2, str3);
        C24750yX.A0G(fx2, 5);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C38391IJo c38391IJoA05 = C38692IVh.A05(c41681s6, 0);
        int i = EnumC22631Aot.PRIMARY.colorInt;
        C38692IVh c38692IVh = c38391IJoA05.A01;
        c38692IVh.A0F = i;
        c38692IVh.A0G = c38391IJoA05.A02.A05(C2IH.A06.textSizeResId);
        c38391IJoA05.A01.A0V = str;
        C89744Gn c89744GnA0E = c41681s6.A0E(ExH.class, "EventReminderPlanSharingHeaderComponent", -612475342);
        C38692IVh c38692IVh2 = c38391IJoA05.A01;
        c38692IVh2.A0P = c89744GnA0E;
        c38692IVh2.A0D = str.length();
        C38391IJo.A06(c38391IJoA05);
        c38391IJoA05.A0D();
        c26uA012.A2P(c38391IJoA05.A01);
        c26uA012.A1r(AnonymousClass277.ALL);
        c26uA01.A2P(c26uA012.A00);
        C58H c58hA05 = C58G.A05(c41681s6);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A08(c41681s6.A0P(2132034566));
        Gw3 gw3 = new Gw3(fx2, 4);
        C109415Bk c109415Bk = new C109415Bk();
        c109415Bk.A01 = str2;
        c109415Bk.A02 = true;
        c109415Bk.A00 = gw3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22355AkG.A1S(c1083656wA0c, c109415Bk);
        AbstractC22354AkF.A1Q(c58hA05, c1083656wA0c);
        c26uA01.A2O(c58hA05);
        C58H c58hA052 = C58G.A05(c41681s6);
        C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
        c1083656wA0c2.A08(str3);
        c1083656wA0c2.A04 = Gv5.A03(fx2, 29);
        c1083656wA0c2.A05 = null;
        AbstractC22354AkF.A1Q(c58hA052, c1083656wA0c2);
        c26uA01.A2O(c58hA052);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02, this.A03, this.A04};
    }
}
