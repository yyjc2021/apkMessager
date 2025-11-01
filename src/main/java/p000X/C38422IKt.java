package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import redex.C$StoreFenceHelper;

/* renamed from: X.IKt */
/* loaded from: classes8.dex */
public final class C38422IKt extends C1H4 {
    public C29X A00;
    public C37449Hqq A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C37449Hqq c37449Hqq = this.A01;
        JAG jag = (JAG) AbstractC51082Nu.A00(c479229a, c37449Hqq.A0F);
        C36894Hf4 c36894Hf4A00 = JGQ.A00(c479229a);
        C29X c29x = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C39508IqB c39508IqB = new C39508IqB(jag.A01);
        ImageAspectRatio imageAspectRatio = jag.A00;
        C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(c37449Hqq, 28);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        long jA0B = AbstractC165627oS.A0B();
        Integer num3 = C0RG.A0D;
        C29X c29xA003 = C61682qx.A00(c29xA002, num3, 0, jA0B);
        C24750yX.A0G(imageAspectRatio, 3);
        C38544IPl c38544IPl = new C38544IPl();
        c38544IPl.A01 = null;
        c38544IPl.A02 = c39508IqB;
        c38544IPl.A03 = imageAspectRatio;
        c38544IPl.A04 = c43345KdpA1L;
        c38544IPl.A05 = false;
        c38544IPl.A00 = c29xA003;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c38544IPl);
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA004 = C61682qx.A00(C61682qx.A00(null, C0RG.A0G, 0, jA06), num3, 0, jA06);
        long jA08 = AbstractC22357AkI.A08();
        Integer num4 = C0RG.A0u;
        C29X c29xA005 = C61682qx.A00(c29xA004, num4, 0, jA08);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str = jag.A02;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A04;
        C29X c29xA0Q = AbstractC165647oU.A0Q(null, num2, num, 100.0f, 0);
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A1o;
        EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A1Q;
        if (AbstractC42038JuL.A0E(c2h4A0V2, EnumC40025Iyp.A0h)) {
            num = C0RG.A0C;
        }
        if (!jag.A03) {
            num2 = num4;
        }
        C43753Kkb c43753KkbA00 = C43753Kkb.A00(this, c36894Hf4A00, 20);
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3X;
        EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A3Y;
        EnumC40024Iyo enumC40024Iyo = EnumC40024Iyo.A0S;
        EnumC40030Iyu enumC40030Iyu = EnumC40030Iyu.A1i;
        c2h4A0V2.A00(new C38566IQh(null, c29xA0Q, c36894Hf4A00, null, enumC40033Iyx, null, null, null, EnumC40024Iyo.A0R, EnumC40029Iyt.A1R, C42760KKh.A0F, C42760KKh.A0G, new C39689ItH(enumC40032Iyw, enumC40033Iyx2, enumC40033Iyx3, enumC40024Iyo, EnumC40025Iyp.A0i, enumC40029Iyt, EnumC40029Iyt.A1P, enumC40030Iyu, enumC40030Iyu, num2, num, "Search Images", c43753KkbA00, true), null, str, "", null, C43743KkR.A00(this, 14), null, 1, true));
        return AbstractC165607oQ.A0a(C2H5.A0c(c41681s62, c2h4A0V2, c29xA005), c41681s6, c2h4A0V, c29x);
    }
}
