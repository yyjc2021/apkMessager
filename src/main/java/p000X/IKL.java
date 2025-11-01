package p000X;

import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.psi.model.MetaAIPsiQueryModel;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IKL extends C1H4 {
    public C37462Hr8 A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int size;
        C24750yX.A0G(c479229a, 0);
        MetaAIPsiQueryModel metaAIPsiQueryModel = (MetaAIPsiQueryModel) this.A00.A02.getValue();
        C29X c29xA0P = AbstractC165637oT.A0P(C61682qx.A00(null, C0RG.A06, 0, AbstractC22357AkI.A06()), C0RG.A00, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        List<MetaAIPsiConversationModel> list = metaAIPsiQueryModel.A02;
        if (list != null) {
            Iterator it = list.iterator();
            size = 0;
            while (it.hasNext()) {
                size += ((MetaAIPsiConversationModel) it.next()).A02.size();
            }
        } else {
            size = 0;
        }
        long jA05 = AbstractC165617oR.A05();
        Integer num = C0RG.A0D;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA05);
        Integer numValueOf = Integer.valueOf(size);
        String str = metaAIPsiQueryModel.A00;
        if (str == null) {
            str = "";
        }
        String strA0t = AbstractC22356AkH.A0t(c2h4A0V, numValueOf, str, 2132031157);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0E;
        c2h4A0V.A00(new IQY(null, c29xA00, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2w, enumC40028Iys, C39687ItF.A00, strA0t, null, null, null, 0, 0, false));
        if (list == null) {
            list = C17700kr.A00;
        }
        for (MetaAIPsiConversationModel metaAIPsiConversationModel : list) {
            String str2 = metaAIPsiConversationModel.A00;
            String strA09 = AbstractC480029j.A09(c2h4A0V, AbstractC36437HSs.A0y(metaAIPsiConversationModel.A02), 2132031160);
            String str3 = metaAIPsiConversationModel.A01;
            C43754Kkc c43754KkcA00 = C43754Kkc.A00(metaAIPsiConversationModel, this, 22);
            IPC ipc = new IPC();
            ipc.A01 = str2;
            ipc.A02 = strA09;
            ipc.A00 = str3;
            ipc.A03 = c43754KkcA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(ipc);
        }
        C29X c29xA002 = new C29X(null, null).A00(C61682qx.A00(C61682qx.A00(null, C0RG.A0A, 0, Double.doubleToRawLongBits(21.0d)), num, 0, AbstractC165627oS.A0B()));
        C43744KkS c43744KkSA00 = C43744KkS.A00(this, 46);
        IL5 il5 = new IL5();
        il5.A00 = c29xA002;
        il5.A01 = c43744KkSA00;
        return AbstractC22358AkJ.A0S(il5, c41681s6, c2h4A0V, c29xA0P);
    }
}
