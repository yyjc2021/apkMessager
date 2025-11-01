package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.BvK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25358BvK extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public C25358BvK() {
        super("FigNTSwitchComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1554445437) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            boolean z = ((C27090Coh) obj).A01;
            Object[] objArr = c89744Gn.A03;
            AbstractC41993JtO abstractC41993JtO = (AbstractC41993JtO) objArr[0];
            AbstractC41993JtO abstractC41993JtO2 = (AbstractC41993JtO) objArr[1];
            C25358BvK c25358BvK = (C25358BvK) c4aq;
            L02 l02 = c25358BvK.A01;
            C118825ig c118825ig = c25358BvK.A02;
            C24750yX.A0G(c41681s6, 0);
            C24750yX.A0G(l02, 1);
            Boolean boolValueOf = Boolean.valueOf(z);
            if (c41681s6.A02 != null) {
                AbstractC22364AkP.A10(c41681s6, boolValueOf);
            }
            C24750yX.A0F(c118825ig);
            AbstractC22363AkO.A0X(l02, c118825ig).A00[1] = boolValueOf;
            if (z) {
                if (abstractC41993JtO != null) {
                    abstractC41993JtO.A06();
                    return null;
                }
            } else if (abstractC41993JtO2 != null) {
                abstractC41993JtO2.A06();
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25546ByM c25546ByM = (C25546ByM) AbstractC165617oR.A0K(c41681s6);
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        Boolean boolValueOf = c25546ByM.A00;
        boolean z = c25546ByM.A01;
        boolean zA1Y = AbstractC22357AkI.A1Y(l02);
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, c118825ig, 54);
        AbstractC41993JtO abstractC41993JtOA052 = C36597Ha8.A05(l02, c118825ig, 57);
        boolean z2 = l02.getBoolean(55, true);
        String string = l02.getString(38);
        boolean z3 = l02.getBoolean(53, zA1Y);
        if (z3 != z) {
            C24750yX.A0F(c118825ig);
            Object objA07 = AbstractC42032JuC.A07(l02, c118825ig);
            C24750yX.A0F(objA07);
            boolValueOf = Boolean.valueOf(z3);
            ((J2G) objA07).A00[1] = boolValueOf;
            if (c41681s6.A02 != null) {
                AbstractC22364AkP.A10(c41681s6, boolValueOf);
            }
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{boolValueOf}, Process.WAIT_RESULT_STOPPED);
            }
        }
        C25408Bw8 c25408Bw8 = new C25408Bw8();
        BWU bwu = new BWU(c25408Bw8, c41681s6, zA1Y ? 1 : 0, zA1Y ? 1 : 0);
        bwu.A00 = c25408Bw8;
        bwu.A01 = c41681s6;
        C24750yX.A0F(boolValueOf);
        boolean zBooleanValue = boolValueOf.booleanValue();
        C25408Bw8 c25408Bw82 = bwu.A00;
        c25408Bw82.A01 = zBooleanValue;
        c25408Bw82.A02 = z2;
        bwu.A00.A00 = z2 ? c41681s6.A0G(C25358BvK.class, "FigNTSwitchComponent", new Object[]{abstractC41993JtOA05, abstractC41993JtOA052}, -1554445437) : null;
        bwu.A2L(string);
        bwu.A0D();
        C25408Bw8 c25408Bw83 = bwu.A00;
        C24750yX.A0C(c25408Bw83);
        return c25408Bw83;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25546ByM();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25546ByM c25546ByM = (C25546ByM) abstractC64162vT;
        L02 l02 = this.A01;
        C24750yX.A0G(l02, 3);
        Boolean boolValueOf = Boolean.valueOf(l02.getBoolean(53, false));
        c25546ByM.A01 = l02.getBoolean(53, false);
        c25546ByM.A00 = boolValueOf;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
