package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;

@Deprecated
/* renamed from: X.Bv2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25340Bv2 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public C25340Bv2() {
        super("FigListItemActionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A01;
        int i = this.A00;
        boolean z = this.A04;
        boolean z2 = this.A05;
        C89744Gn c89744Gn = this.A03;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        if (i == 0) {
            return null;
        }
        C23988BWn c23988BWnA05 = C25409Bw9.A05(c41681s6);
        C25409Bw9 c25409Bw9 = c23988BWnA05.A00;
        c25409Bw9.A00 = fbUserSession;
        c23988BWnA05.A02.set(0);
        c25409Bw9.A02 = z;
        c25409Bw9.A03 = z2;
        c25409Bw9.A01 = c89744Gn;
        c23988BWnA05.A0L();
        c23988BWnA05.A1K(C01882._name_removed__res_0x7f190002);
        c23988BWnA05.A1A(C01882._name_removed__res_0x7f190002);
        c23988BWnA05.A0G();
        c23988BWnA05.A2L(null);
        AbstractC88894Cm.A05(c23988BWnA05.A02, c23988BWnA05.A03, zA0Q ? 1 : 0);
        c23988BWnA05.A0D();
        return c23988BWnA05.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Boolean boolValueOf = Boolean.valueOf(this.A04);
        C89744Gn c89744Gn = this.A03;
        Integer numA10 = AbstractC93734aB.A10();
        return new Object[]{null, boolValueOf, c89744Gn, numA10, numA10, this.A01, this.A02, Boolean.valueOf(this.A05), null, null, null, Integer.valueOf(this.A00), numA10};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25340Bv2 c25340Bv2 = (C25340Bv2) super.makeShallowCopy();
        c25340Bv2.A02 = AbstractC93754aD.A0R(c25340Bv2.A02);
        return c25340Bv2;
    }
}
