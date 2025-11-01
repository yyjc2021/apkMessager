package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.6WN */
/* loaded from: classes4.dex */
public final class C6WN extends AbstractC1518678r {
    public C0X0 A00;
    public JWQ A01;
    public ThreadSummary A02;
    public String A03;
    public InterfaceC76673fl A04;
    public final Context A05 = (Context) AbstractC272018e.A09(null, 66026);
    public final C0M4 A08 = new C271818c(16421);
    public final C0M4 A07 = new C271918d((InterfaceC76673fl) null, 69316);
    public final View.OnClickListener A09 = new ViewOnClickListenerC36454HTp(this, 0);
    public final C0M4 A06 = new C271918d((InterfaceC76673fl) null, 68401);

    public C6WN(C45U c45u) {
        this.A04 = c45u.BBz();
    }

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return 2132025174;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "LABEL_CHAT";
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        EnumC39941IxO enumC39941IxO;
        C58462jc c58462jc = super.A00;
        C58462jc c58462jc2 = super.A01;
        if (c58462jc == null || c58462jc2 == null) {
            return;
        }
        String strA0m = c58462jc.A0m();
        C0M4 c0m4 = this.A07;
        ((C135256Vv) c0m4.get()).A03(C0RG.A0L, strA0m);
        C41681s6 c41681s6 = new C41681s6(context);
        String strA0m2 = c58462jc2.A0m();
        C58462jc c58462jcA0y = c58462jc2.A0y();
        if (c58462jcA0y != null) {
            C4GG it = c58462jcA0y.A0c(-1614095138, C58462jc.class, -1803249802).iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                String strA0v = ht4A0V.A0v(GraphQLStringDefUtil.A00(), "GraphQLMarketplaceThreadLabelType", -1649475163);
                if (strA0v != null && !strA0v.contentEquals("CUSTOM_LABEL")) {
                    enumC39941IxO = (EnumC39941IxO) EnumC39941IxO.A00.get(ht4A0V.A0v(GraphQLStringDefUtil.A00(), "GraphQLMarketplaceThreadLabelType", -1649475163));
                    break;
                }
            }
            enumC39941IxO = null;
        } else {
            enumC39941IxO = null;
        }
        JTM jtm = new JTM(fbUserSession, c41681s6, this, strA0m2, strA0m);
        C38668IUj c38668IUj = new C38668IUj();
        C154517Jo c154517Jo = new C154517Jo(c38668IUj, c41681s6, 0, 0);
        String[] strArr = {"addLabelHandler", "dismissListener", "fbUserSession", "forSaleItemGraphQL", "fragmentManager", "initialStatusLabel", "messageThreadGraphQL", "sessionId", "threadSummary"};
        c154517Jo.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(9);
        c154517Jo.A02 = bitSetA1D;
        c154517Jo.A01 = c38668IUj;
        c154517Jo.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38668IUj.A02 = fbUserSession;
        bitSetA1D.set(2);
        c38668IUj.A06 = enumC39941IxO;
        bitSetA1D.set(5);
        c38668IUj.A00 = this.A09;
        bitSetA1D.set(1);
        c38668IUj.A03 = c58462jc;
        bitSetA1D.set(3);
        c38668IUj.A04 = c58462jc2;
        bitSetA1D.set(6);
        c38668IUj.A07 = this.A02;
        bitSetA1D.set(8);
        c38668IUj.A05 = jtm;
        bitSetA1D.set(0);
        c38668IUj.A01 = this.A00;
        bitSetA1D.set(4);
        c38668IUj.A08 = this.A03;
        AbstractC93744aC.A1G(c154517Jo, bitSetA1D, strArr, 7, 9);
        C38668IUj c38668IUj2 = c154517Jo.A01;
        JWQ jwq = new JWQ();
        jwq.A00 = context;
        this.A01 = jwq;
        jwq.A00(c38668IUj2, 2132025173);
        ((C135256Vv) c0m4.get()).A05("messenger_banner_label_chat_bottom_sheet", strA0m);
    }
}
