package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.BvA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25348BvA extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public C25348BvA() {
        super("FigNTRadioButtonComponent");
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
            C4AQ c4aq = c89744Gn.A00.A01;
            boolean z = ((C27090Coh) obj).A01;
            AbstractC41993JtO abstractC41993JtO = (AbstractC41993JtO) AbstractC22354AkF.A0v(c89744Gn);
            C25348BvA c25348BvA = (C25348BvA) c4aq;
            L02 l02 = c25348BvA.A01;
            C118825ig c118825ig = c25348BvA.A02;
            C24750yX.A0J(l02, c118825ig);
            C24750yX.A0G(abstractC41993JtO, 5);
            J2G j2gA0X = AbstractC22363AkO.A0X(l02, c118825ig);
            j2gA0X.A00[1] = Boolean.valueOf(z);
            AbstractC42032JuC.A01(c118825ig).A01.A06(c118825ig, new RunnableC28844Dhh(abstractC41993JtO, l02, c118825ig, z));
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25511Bxn c25511Bxn = (C25511Bxn) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        boolean z = c25511Bxn.A00;
        AbstractC93764aE.A0j(1, fbUserSession, l02, c118825ig);
        AbstractC22363AkO.A0X(l02, c118825ig).A00[1] = Boolean.valueOf(z);
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, c118825ig, 54);
        boolean z2 = l02.getBoolean(55, true);
        String string = l02.getString(38);
        C23988BWn c23988BWnA05 = C25409Bw9.A05(c41681s6);
        c23988BWnA05.A00.A00 = fbUserSession;
        c23988BWnA05.A02.set(0);
        c23988BWnA05.A00.A02 = l02.getBoolean(53, false);
        c23988BWnA05.A00.A01 = (!z2 || abstractC41993JtOA05 == null) ? null : c41681s6.A0G(C25348BvA.class, "FigNTRadioButtonComponent", new Object[]{abstractC41993JtOA05}, -952092468);
        c23988BWnA05.A2L(string);
        AbstractC88894Cm.A05(c23988BWnA05.A02, c23988BWnA05.A03, 1);
        c23988BWnA05.A0D();
        C25409Bw9 c25409Bw9 = c23988BWnA05.A00;
        C24750yX.A0C(c25409Bw9);
        return c25409Bw9;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25511Bxn();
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
