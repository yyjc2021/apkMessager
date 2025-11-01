package p000X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IND extends C1H4 {
    public float A00;
    public AnonymousClass473 A01;
    public C40921JYa A02;
    public String A03;
    public Function1 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c38566IQh;
        C24750yX.A0G(c479229a, 0);
        C36894Hf4 c36894Hf4A00 = JGQ.A00(c479229a);
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43760Kki.A01(c479229a, 46), new Object[]{EnumC40032Iyw.A1h});
        C2JG c2jgA00 = C2JB.A00(c479229a, C43760Kki.A01(c36894Hf4A00, 45));
        C29Y c29y = C29X.A02;
        float f = this.A00;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, f, 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = this.A03;
        if (str != null && str.length() != 0) {
            Integer num2 = C0RG.A00;
            C29X c29xA0g = AbstractC22362AkN.A0g(AbstractC22361AkM.A0O(AbstractC165637oT.A0P(null, num2, 0), num, 1), C0RG.A0N, true);
            long jA0A = AbstractC165637oT.A0A(28.0f);
            long jA04 = AbstractC165617oR.A04();
            String str2 = this.A03;
            boolean z = this.A05;
            EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0a;
            C40938JYs c40938JYs = new C40938JYs();
            c40938JYs.A01 = 50;
            c40938JYs.A00 = 100;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C41780JnQ c41780JnQ = new C41780JnQ(null, c40938JYs, enumC40028Iys, num2, null, z, true, true, false, false, false, false);
            AnonymousClass473 anonymousClass473 = this.A01;
            boolean zA1X = C18N.A1X(C1CO.A0B(anonymousClass473, 0), 36325351626332456L);
            AbstractC22360AkL.A1N(str2, anonymousClass473);
            IR3 ir3 = new IR3();
            ir3.A06 = str2;
            ir3.A07 = null;
            ir3.A03 = c41780JnQ;
            ir3.A00 = anonymousClass473;
            ir3.A02 = null;
            ir3.A01 = null;
            ir3.A04 = enumC40028Iys;
            ir3.A08 = zA1X;
            ir3.A09 = false;
            ir3.A05 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(new C22828AsM(ir3, c29xA0g, null, null, null, null, jA0A, jA04, false, true, true, false, true, true));
        }
        if (this.A02 == null) {
            c38566IQh = AbstractC22352AkD.A0P();
        } else {
            Object objA0M = c2h4A0V.A00.A0M(InterfaceC44222Kt4.class);
            if (objA0M == null) {
                throw AnonymousClass001.A0O();
            }
            long jA042 = AbstractC22352AkD.A04(C41837JqI.A00((InterfaceC44222Kt4) objA0M).DAv(EnumC40029Iyt.A1W));
            C43754Kkc c43754KkcA00 = C43754Kkc.A00(c36894Hf4A00, this, 10);
            String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026399);
            EnumC22924Atw enumC22924Atw = EnumC22924Atw.A06;
            C42274K1f c42274K1f = new C42274K1f(c43754KkcA00, 8);
            boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
            C43754Kkc c43754KkcA002 = C43754Kkc.A00(c36894Hf4A00, c43754KkcA00, 8);
            EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A06;
            EnumC40030Iyu enumC40030Iyu = EnumC40030Iyu.A08;
            EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A1v;
            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2G;
            EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3f;
            EnumC40024Iyo enumC40024Iyo = EnumC40024Iyo.A0K;
            String strA082 = AbstractC480029j.A08(c2h4A0V, 2132026399);
            C39689ItH c39689ItH = new C39689ItH(enumC40032Iyw, enumC40033Iyx2, enumC40033Iyx, enumC40024Iyo, EnumC40025Iyp.A0i, enumC40029Iyt, enumC40029Iyt, enumC40030Iyu, enumC40030Iyu, C0RG.A00, num, strA082, c43754KkcA002, zA1Y);
            C43760Kki c43760KkiA01 = C43760Kki.A01(c36894Hf4A00, 44);
            JR7 jr7 = new JR7();
            jr7.A00 = drawableA00;
            jr7.A01 = c43760KkiA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            EnumC40024Iyo enumC40024Iyo2 = EnumC40024Iyo.A0X;
            EnumC40029Iyt enumC40029Iyt2 = EnumC40029Iyt.A1X;
            EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A3I;
            c38566IQh = new C38566IQh(c42274K1f, AbstractC22362AkN.A0N(AbstractC22362AkN.A0L(AbstractC36438HSt.A0i(null, 0, jA042), 12.0d, 0), 8.0d, 0), c36894Hf4A00, enumC22924Atw, EnumC40033Iyx.A04, enumC40033Iyx3, enumC40033Iyx3, enumC40033Iyx3, enumC40024Iyo2, enumC40029Iyt2, C42760KKh.A0F, C42760KKh.A0G, c39689ItH, jr7, strA08, "", C43754Kkc.A00(c36894Hf4A00, c2jgA00, 9), null, null, 1, true);
        }
        return AbstractC165607oQ.A0Y(c38566IQh, c41681s6, c2h4A0V, c29xA0d);
    }
}
