package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.IKu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38423IKu extends C1H4 {
    public C29X A00;
    public C37456Hr1 A01;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        IMN imn;
        C24750yX.A0G(c479229a, 0);
        C37456Hr1 c37456Hr1 = this.A01;
        JZF jzf = (JZF) AbstractC51082Nu.A00(c479229a, c37456Hr1.A0B);
        C36894Hf4 c36894Hf4A00 = JGQ.A00(c479229a);
        C2JI.A00(c479229a, C43753Kkb.A00(this, c36894Hf4A00, 22), new Object[]{c37456Hr1});
        C29X c29x = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s62, c29xA002, EnumC51922Rv.GLOBAL, "null_state_visibility");
        InterfaceC44171KsF interfaceC44171KsF = jzf.A00;
        if (C24750yX.areEqual(interfaceC44171KsF, C42812KMj.A00)) {
            C24750yX.A0G(c29xA0X, 2);
            C38425IKw c38425IKw = new C38425IKw();
            c38425IKw.A01 = false;
            c38425IKw.A00 = c29xA0X;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            imn = c38425IKw;
        } else if (C24750yX.areEqual(interfaceC44171KsF, C42813KMk.A00)) {
            C24750yX.A0G(c29xA0X, 2);
            C38425IKw c38425IKw2 = new C38425IKw();
            c38425IKw2.A01 = true;
            c38425IKw2.A00 = c29xA0X;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            imn = c38425IKw2;
        } else {
            if (!(interfaceC44171KsF instanceof C42811KMi)) {
                throw C18N.A16();
            }
            C40318J9n c40318J9n = ((C42811KMi) interfaceC44171KsF).A00;
            String str = jzf.A01;
            C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(c37456Hr1, 29);
            AbstractC22361AkM.A0y(1, c40318J9n, c43345KdpA1L, c29xA0X);
            IMN imn2 = new IMN();
            imn2.A01 = c40318J9n;
            imn2.A02 = str;
            imn2.A03 = c43345KdpA1L;
            imn2.A00 = c29xA0X;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            imn = imn2;
        }
        c2h4A0V.A00(imn);
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0Y = AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(C0RG.A0G, 0, jA06), 0, jA06);
        long jA08 = AbstractC22357AkI.A08();
        Integer num3 = C0RG.A0u;
        C29X c29xA003 = C61682qx.A00(c29xA0Y, num3, 0, jA08);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str2 = jzf.A02;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A04;
        C43344Kdo c43344KdoA1M = AbstractC36435HSq.A1M(c37456Hr1, 9);
        C29X c29xA0Y2 = AbstractC165627oS.A0Y(AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0), num, C43990Kol.A01(c36894Hf4A00, 2));
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A1o;
        EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A1Q;
        if (AbstractC42038JuL.A0E(c2h4A0V2, EnumC40025Iyp.A0h)) {
            num2 = C0RG.A0C;
        }
        if (!jzf.A03) {
            num = num3;
        }
        C43753Kkb c43753KkbA00 = C43753Kkb.A00(this, c36894Hf4A00, 23);
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3X;
        EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A3Y;
        EnumC40024Iyo enumC40024Iyo = EnumC40024Iyo.A0S;
        EnumC40030Iyu enumC40030Iyu = EnumC40030Iyu.A1i;
        c2h4A0V2.A00(new C38566IQh(null, c29xA0Y2, c36894Hf4A00, null, enumC40033Iyx, null, null, null, EnumC40024Iyo.A0R, EnumC40029Iyt.A1R, C42760KKh.A0F, C42760KKh.A0G, new C39689ItH(enumC40032Iyw, enumC40033Iyx2, enumC40033Iyx3, enumC40024Iyo, EnumC40025Iyp.A0i, enumC40029Iyt, EnumC40029Iyt.A1P, enumC40030Iyu, enumC40030Iyu, num, num2, "Search Images", c43753KkbA00, true), null, str2, "", null, null, c43344KdoA1M, 1, true));
        return AbstractC165607oQ.A0a(C2H5.A0c(c41681s62, c2h4A0V2, c29xA003), c41681s6, c2h4A0V, c29x);
    }
}
