package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.resharehub.model.ReshareHubTabModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Bgr */
/* loaded from: classes6.dex */
public final class C24504Bgr extends C1H4 {
    public FbUserSession A00;
    public C26921Clk A01;
    public ThreadKey A02;
    public MigColorScheme A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C27796D4r c27796D4r = (C27796D4r) AbstractC272018e.A05(82140);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        List<ReshareHubTabModel> listA02 = c27796D4r.A02(C41681s6.A00(c41681s6), fbUserSession, this.A02, this.A04);
        if (listA02.isEmpty()) {
            return null;
        }
        float size = 100.0f / listA02.size();
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, new C29680DwZ(listA02, 7));
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(c29xA00, num2, 100.0f, 0), num, AbstractC22357AkI.A0M(this.A03), 2);
        C28u c28u = C28u.CENTER;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        for (ReshareHubTabModel reshareHubTabModel : listA02) {
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            boolean zA1W = C18O.A1W(reshareHubTabModel.A03, c2jgA0T.A00());
            C64X c64x = new C64X(C0CS.A00(AbstractC480329m.A00(c479229a), 14.0f), zA1W ? this.A03.BCk() : 0);
            C29X c29xA0W = AbstractC22360AkL.A0W(C61682qx.A00(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0q(num, size, 0), num2, 100.0f, 0), C0RG.A08, 0, AbstractC480029j.A00(c479229a)), new C22549AnT(22, c2jgA0T, reshareHubTabModel, this), 2);
            String str = reshareHubTabModel.A05;
            if (str != null) {
                c29xA0W = AbstractC165637oT.A0U(c29xA0W, str, 0);
            }
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            C29X c29xA012 = C61692qy.A01(AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0), num, c64x, 2);
            if (str != null) {
                c29xA012 = AbstractC165637oT.A0U(c29xA012, str, 0);
            }
            C41681s6 c41681s62 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V3);
            AbstractC22356AkH.A1D(c2ggA0K);
            c2ggA0K.A1o(c28u);
            AbstractC165617oR.A16(c2ggA0K, reshareHubTabModel.A02, c45761zkA0O);
            MigColorScheme migColorScheme = this.A03;
            c2ggA0K.A2P(zA1W ? migColorScheme.B7P() : migColorScheme.Ask());
            AbstractC165617oR.A17(c2ggA0K, c2h4A0V3);
            AbstractC22355AkG.A1J(c41681s62, c2h4A0V3, c2h4A0V2, c29xA012);
            AbstractC22355AkG.A1J(c41681s6, c2h4A0V2, c2h4A0V, c29xA0W);
        }
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA01);
    }
}
