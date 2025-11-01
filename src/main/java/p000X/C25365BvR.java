package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.BvR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25365BvR extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public C25365BvR() {
        super("FigNTCheckBoxComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -952092468) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            boolean z = ((C27090Coh) obj).A01;
            Object[] objArr = c89744Gn.A03;
            AbstractC41993JtO abstractC41993JtO = (AbstractC41993JtO) objArr[0];
            AbstractC41993JtO abstractC41993JtO2 = (AbstractC41993JtO) objArr[1];
            C25365BvR c25365BvR = (C25365BvR) c4aq;
            L02 l02 = c25365BvR.A01;
            C118825ig c118825ig = c25365BvR.A02;
            C24750yX.A0H(c41681s6, 0, l02);
            C24750yX.A0F(c118825ig);
            J2G j2gA0X = AbstractC22363AkO.A0X(l02, c118825ig);
            Boolean boolValueOf = Boolean.valueOf(z);
            j2gA0X.A00[1] = boolValueOf;
            if (z) {
                if (abstractC41993JtO != null) {
                    abstractC41993JtO.A06();
                }
            } else if (abstractC41993JtO2 != null) {
                abstractC41993JtO2.A06();
            }
            if (c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC165627oS.A0W(boolValueOf, 0), "updateState:FigNTCheckBoxComponent.updateChecked");
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25545ByL c25545ByL = (C25545ByL) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        boolean z = c25545ByL.A00;
        boolean z2 = c25545ByL.A01;
        C24750yX.A0H(fbUserSession, 1, l02);
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, c118825ig, 54);
        AbstractC41993JtO abstractC41993JtOA052 = C36597Ha8.A05(l02, c118825ig, 57);
        boolean z3 = l02.getBoolean(55, true);
        String string = l02.getString(38);
        boolean z4 = l02.getBoolean(53, false);
        if (z2 != z4) {
            C24750yX.A0F(c118825ig);
            J2G j2gA0X = AbstractC22363AkO.A0X(l02, c118825ig);
            Boolean boolValueOf = Boolean.valueOf(z4);
            j2gA0X.A00[1] = boolValueOf;
            if (c41681s6.A02 != null) {
                AbstractC22364AkP.A10(c41681s6, boolValueOf);
            }
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{boolValueOf}, Process.WAIT_RESULT_STOPPED);
            }
            z = z4;
        }
        BWl bWlA05 = C25460Bwy.A05(c41681s6);
        C25460Bwy c25460Bwy = bWlA05.A00;
        c25460Bwy.A02 = fbUserSession;
        bWlA05.A02.set(0);
        c25460Bwy.A04 = Boolean.valueOf(z);
        bWlA05.A00.A03 = z3 ? c41681s6.A0G(C25365BvR.class, "FigNTCheckBoxComponent", new Object[]{abstractC41993JtOA05, abstractC41993JtOA052}, -952092468) : null;
        bWlA05.A2L(string);
        AbstractC88894Cm.A01(bWlA05.A02, bWlA05.A03);
        bWlA05.A0D();
        C25460Bwy c25460Bwy2 = bWlA05.A00;
        C24750yX.A0C(c25460Bwy2);
        return c25460Bwy2;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25545ByL();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25545ByL c25545ByL = (C25545ByL) abstractC64162vT;
        L02 l02 = this.A01;
        C24750yX.A0G(l02, 3);
        boolean z = l02.getBoolean(53, false);
        c25545ByL.A01 = z;
        c25545ByL.A00 = z;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
