package p000X;

import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.psi.model.MetaAiPsiMessageModel;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IMR extends C1H4 {
    public MetaAIPsiConversationModel A00;
    public C37462Hr8 A01;
    public String A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Object objA0M = c41681s6A0N.A0M(InterfaceC44222Kt4.class);
        if (objA0M == null) {
            throw AnonymousClass001.A0O();
        }
        InterfaceC44803L6i interfaceC44803L6iA00 = C41837JqI.A00((InterfaceC44222Kt4) objA0M);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C29Y c29y = C29X.A02;
        long jA06 = AbstractC165617oR.A06();
        Integer num = C0RG.A06;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA06);
        boolean z = this.A03;
        long jA04 = z ? AbstractC22352AkD.A04(interfaceC44803L6iA00.DAv(EnumC40029Iyt.A05) + 16.0f) : AbstractC165617oR.A04();
        Integer num2 = C0RG.A03;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jA04);
        long jA042 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z2 = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        C29X c29xA0G = AbstractC22362AkN.A0G(null, 10.0d, 0);
        MetaAIPsiConversationModel metaAIPsiConversationModel = this.A00;
        List<MetaAiPsiMessageModel> list = metaAIPsiConversationModel.A02;
        String strA0A = AbstractC480029j.A0A(anonymousClass655A0Y, new Object[]{AbstractC36437HSs.A0y(list), metaAIPsiConversationModel.A00, this.A02}, 2132031156);
        AnonymousClass655.A00(new IQY(null, c29xA0G, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0E, C39687ItF.A00, strA0A, null, null, null, 0, 0, false), anonymousClass655A0Y, AbstractC93724aA.A00(1637), false);
        for (MetaAiPsiMessageModel metaAiPsiMessageModel : list) {
            String str = metaAiPsiMessageModel.A00;
            IKK ikk = new IKK();
            ikk.A00 = metaAiPsiMessageModel;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass655.A00(ikk, anonymousClass655A0Y, str, false);
        }
        c2h4A0V.A00(new C120995n2(c4fk, null, null, null, null, c29xA002, null, AnonymousClass657.A05(c41681s6, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA042), z2), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
        if (z) {
            int iA00 = InterfaceC44637Kzw.A00(AbstractC41986JtH.A03(c2h4A0V), interfaceC44803L6iA00, EnumC40033Iyx.A1i);
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num3 = C0RG.A0Y;
            C29X c29xA0Q = AbstractC165637oT.A0Q(C61682qx.A00(AbstractC22362AkN.A0W(AbstractC22362AkN.A0V(AbstractC36438HSt.A0i(C61692qy.A01(null, num3, c2gd, 1), 1, jA042), AbstractC165607oQ.A0s(num3, 1, jA042), 1, jA042), AbstractC165607oQ.A0s(num, 0, jA06), 0, AbstractC165627oS.A0B()), num2, 0, jA06), C0RG.A00, iA00, 2);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            C43744KkS c43744KkSA00 = C43744KkS.A00(this, 45);
            IL5 il5 = new IL5();
            il5.A00 = null;
            il5.A01 = c43744KkSA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC165627oS.A1I(il5, c41681s6, c2h4A0V2, c2h4A0V, c29xA0Q);
        }
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
