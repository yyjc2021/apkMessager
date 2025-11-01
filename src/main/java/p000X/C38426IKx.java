package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.IKx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38426IKx extends C1H4 {
    public C29X A00;
    public C37447Hqo A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C37447Hqo c37447Hqo = this.A01;
        C40337JAg c40337JAg = (C40337JAg) AbstractC51082Nu.A00(c479229a, c37447Hqo.A0K);
        C36894Hf4 c36894Hf4A00 = JGQ.A00(c479229a);
        KAA kaaA01 = AbstractC41084Jbt.A01(c479229a, "android.permission.WRITE_EXTERNAL_STORAGE", null);
        C29X c29x = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = c40337JAg.A03;
        String str2 = c40337JAg.A02;
        ImageAspectRatio imageAspectRatio = c40337JAg.A00;
        List list = c40337JAg.A04;
        boolean z = c40337JAg.A06;
        C43346Kdu c43346Kdu = new C43346Kdu(c37447Hqo, 7);
        C43344Kdo c43344KdoA1M = AbstractC36435HSq.A1M(c37447Hqo, 10);
        C43346Kdu c43346Kdu2 = new C43346Kdu(c37447Hqo, 8);
        C43344Kdo c43344KdoA1M2 = AbstractC36435HSq.A1M(c37447Hqo, 11);
        C44056Kpt c44056Kpt = new C44056Kpt(c2h4A0V, kaaA01, this);
        C29Y c29y = C29X.A02;
        AbstractC22363AkO.A1U(str, str2, imageAspectRatio, list);
        C38497INq c38497INq = new C38497INq();
        c38497INq.A03 = str;
        c38497INq.A02 = str2;
        c38497INq.A01 = imageAspectRatio;
        c38497INq.A04 = list;
        c38497INq.A07 = c43346Kdu;
        c38497INq.A09 = c44056Kpt;
        c38497INq.A0A = z;
        c38497INq.A06 = c43344KdoA1M;
        c38497INq.A08 = c43346Kdu2;
        c38497INq.A05 = c43344KdoA1M2;
        c38497INq.A00 = c29y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c38497INq);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        long jA08 = AbstractC22357AkI.A08();
        Integer num2 = C0RG.A0u;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jA08);
        long jA06 = AbstractC165617oR.A06();
        Integer num3 = C0RG.A0G;
        C29X c29xA0Y = AbstractC22362AkN.A0Y(c29xA002, AbstractC165607oQ.A0s(num3, 0, jA06), 0, jA06);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str3 = c40337JAg.A01;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A04;
        EnumC22924Atw enumC22924Atw = EnumC22924Atw.A05;
        C43344Kdo c43344KdoA1M3 = AbstractC36435HSq.A1M(c37447Hqo, 12);
        C29X c29xA003 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num4 = C0RG.A01;
        C29X c29xA0T = AbstractC165637oT.A0T(C61682qx.A00(C61672qw.A00(c29xA003, num4, 100.0f, 0), num3, 0, jA06), C0RG.A02, C43953Ko1.A00);
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A1o;
        EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A1Q;
        if (AbstractC42038JuL.A0E(c2h4A0V2, EnumC40025Iyp.A0h)) {
            num4 = C0RG.A0C;
        }
        if (!c40337JAg.A05) {
            num = num2;
        }
        C43753Kkb c43753KkbA00 = C43753Kkb.A00(this, c36894Hf4A00, 41);
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3X;
        EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A3Y;
        EnumC40024Iyo enumC40024Iyo = EnumC40024Iyo.A0S;
        EnumC40030Iyu enumC40030Iyu = EnumC40030Iyu.A1i;
        c2h4A0V2.A00(new C38566IQh(null, c29xA0T, c36894Hf4A00, enumC22924Atw, enumC40033Iyx, null, null, null, EnumC40024Iyo.A0R, EnumC40029Iyt.A1R, C42760KKh.A0F, C42760KKh.A0G, new C39689ItH(enumC40032Iyw, enumC40033Iyx2, enumC40033Iyx3, enumC40024Iyo, EnumC40025Iyp.A0i, enumC40029Iyt, EnumC40029Iyt.A1P, enumC40030Iyu, enumC40030Iyu, num, num4, "Search Images", c43753KkbA00, true), null, str3, "", null, c43344KdoA1M3, null, 3, true));
        return AbstractC165607oQ.A0a(C2H5.A0c(c41681s62, c2h4A0V2, c29xA0Y), c41681s6, c2h4A0V, c29x);
    }
}
