package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Buw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25334Buw extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    public C25334Buw() {
        super("GlimmeringPickerLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C24750yX.A0G(c41681s6, 0);
        BWW bwwA05 = C25483BxL.A05(c41681s6);
        C59F c59f = new C59F();
        c59f.A01 = AbstractC22358AkJ.A04(c41681s6.A0C) == 2 ? 7 : 4;
        bwwA05.A01.A0A = c59f.ACS();
        C1GE c1ge = C1GE.A02;
        bwwA05.A01.A07 = c41681s6.A0D(C25334Buw.class, "GlimmeringPickerLayout", 1357096896);
        C89744Gn c89744GnA06 = c41681s6.A06(c1ge, C25334Buw.class, "GlimmeringPickerLayout", AnonymousClass001.A1Z(i), -1365100522);
        C25483BxL c25483BxL = bwwA05.A01;
        c25483BxL.A08 = c89744GnA06;
        bwwA05.A0b(100.0f);
        bwwA05.A0q(100.0f);
        c25483BxL.A0B = true;
        bwwA05.A0D();
        C25483BxL c25483BxL2 = bwwA05.A01;
        C24750yX.A0C(c25483BxL2);
        return c25483BxL2;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1365100522:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                int iA01 = AnonymousClass001.A01(c89744Gn.A03[0]);
                C44101wk c44101wk = ((C27094Col) obj).A00;
                C24750yX.A0H(c41681s6, 0, c44101wk);
                C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
                c2q1A00.A06(AbstractC12100Xa.A0m(new C066307b(1, 12)));
                c2q1A00.A05(c41681s6.A06(C1GE.A02, C25334Buw.class, "GlimmeringPickerLayout", AnonymousClass001.A1Z(iA01), 1463818325));
                return c2q1A00.A01();
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 1357096896:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s62 = c1gf.A00;
                C25334Buw c25334Buw = (C25334Buw) c4aq;
                FbUserSession fbUserSession = c25334Buw.A00;
                MigColorScheme migColorScheme = c25334Buw.A01;
                C24750yX.A0G(c41681s62, 0);
                C18P.A1I(fbUserSession, migColorScheme);
                C480129k c480129kA05 = C29h.A05(c41681s62);
                c480129kA05.A2P(fbUserSession);
                AbstractC22356AkH.A1I(c480129kA05, migColorScheme);
                C29h c29h = c480129kA05.A01;
                c29h.A00 = 3;
                c29h.A0C = false;
                AbstractC165617oR.A1C(c480129kA05, EnumC45451zD.A05);
                c480129kA05.A15(migColorScheme.AlR());
                return c480129kA05.A2N();
            case 1463818325:
                C41681s6 c41681s63 = c89744Gn.A00.A00;
                int iA012 = AnonymousClass001.A01(c89744Gn.A03[0]);
                int i = ((C2QO) obj).A00;
                C24750yX.A0G(c41681s63, 0);
                C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s63, null);
                anonymousClass273A01.A2V();
                BZJ bzjA05 = C25379Bvf.A05(c41681s63);
                bzjA05.A2R(EnumC25909CJh.A04);
                C27773D3j.A00(bzjA05, i);
                bzjA05.A0G();
                int size = View.MeasureSpec.getSize(iA012);
                Context contextA00 = C41681s6.A00(c41681s63);
                bzjA05.A0p(C0CS.A01(contextA00, (size / (AbstractC22358AkJ.A04(contextA00) == 2 ? 7 : 4)) - 12.0f));
                bzjA05.A0a(C0CS.A01(contextA00, (View.MeasureSpec.getSize(iA012) / (AbstractC22358AkJ.A04(contextA00) == 2 ? 7 : 4)) - 12.0f));
                anonymousClass273A01.A2P(bzjA05.A2N());
                anonymousClass273A01.A0z(6.0f);
                c2q5A0X.A03(anonymousClass273A01);
                return new C2Q6(c2q5A0X);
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
        return new Object[]{this.A01, this.A00};
    }
}
