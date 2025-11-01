package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.BitSet;

/* renamed from: X.Bv7 */
/* loaded from: classes6.dex */
public final class C25345Bv7 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CallerContext A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public BTS A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C26788CjZ A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A07;

    public C25345Bv7() {
        super("CategoryOrganizationLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA2N;
        C25548ByO c25548ByO = (C25548ByO) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorScheme = this.A06;
        int i = this.A00;
        InterfaceC36401HRb interfaceC36401HRb = this.A07;
        C26788CjZ c26788CjZ = this.A05;
        CallerContext callerContext = this.A03;
        C0X0 c0x0 = this.A01;
        BTS bts = this.A04;
        C57162hE c57162hE = c25548ByO.A00;
        C22947AuK c22947AuK = c25548ByO.A01;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A0u(2, migColorScheme, interfaceC36401HRb, c26788CjZ, callerContext);
        AbstractC22362AkN.A1U(c0x0, bts, c57162hE);
        C24750yX.A0G(c22947AuK, 10);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A1m(c57162hE);
        c93934aXA05.A2c(false);
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2S(i);
        c93934aXA05.A2P();
        c93934aXA05.A2V(interfaceC36401HRb);
        c93934aXA05.A2a(false);
        AbstractC22355AkG.A1E(c26uA01, c93934aXA05);
        if (((ImmutableList) bts.A01).isEmpty() && ((ImmutableMap) bts.A00).isEmpty()) {
            BXS bxsA05 = C25380Bvg.A05(c41681s6);
            C25380Bvg c25380Bvg = bxsA05.A01;
            c25380Bvg.A00 = fbUserSession;
            BitSet bitSet = bxsA05.A02;
            bitSet.set(1);
            c25380Bvg.A02 = migColorScheme;
            bitSet.set(0);
            bxsA05.A01.A01 = new C27599CyL(DFG.A00(c26788CjZ, 46), null, c41681s6.A0P(2132019907), 2132019908, 2132019909);
            BitSet bitSet2 = bxsA05.A02;
            bitSet2.set(2);
            AbstractC88894Cm.A03(bitSet2, bxsA05.A03);
            bxsA05.A0D();
            c1gbA2N = bxsA05.A01;
        } else {
            C2Sd c2SdA05 = C2SV.A05(new C44101wk(c41681s6));
            c2SdA05.A2a(true);
            c2SdA05.A0J();
            c2SdA05.A2R(c22947AuK);
            AbstractC22352AkD.A1I(c41681s6);
            C25611BzP c25611BzP = new C25611BzP();
            c25611BzP.A01 = fbUserSession;
            c25611BzP.A05 = migColorScheme;
            c25611BzP.A04 = c26788CjZ;
            c25611BzP.A02 = callerContext;
            c25611BzP.A00 = c0x0;
            c25611BzP.A03 = bts;
            c2SdA05.A2W(c25611BzP);
            c2SdA05.A01.A04 = R.id._name_removed__res_0x7f0b0414;
            c1gbA2N = c2SdA05.A2N();
        }
        return AbstractC165607oQ.A0X(c26uA01, c1gbA2N);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25548ByO();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25548ByO c25548ByO = (C25548ByO) abstractC64162vT;
        C24750yX.A0G(c41681s6, 0);
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        C22947AuK c22947AuK = new C22947AuK(c41681s6, c57162hEA0Q);
        c25548ByO.A00 = c57162hEA0Q;
        c25548ByO.A01 = c22947AuK;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A04, this.A06, this.A02, this.A01, this.A05, Integer.valueOf(this.A00), this.A07};
    }
}
