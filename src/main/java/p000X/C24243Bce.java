package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.resharehub.model.ReshareHubPreviewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bce, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24243Bce extends C1H4 {
    public FbUserSession A00;
    public ReshareHubPreviewModel A01;
    public MigColorScheme A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0093  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C38404IKb c38404IKb;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        ReshareHubPreviewModel reshareHubPreviewModel = this.A01;
        String str = reshareHubPreviewModel.A09;
        int iHashCode = str.hashCode();
        if (iHashCode != 2511386) {
            if (iHashCode != 76105234) {
                if (iHashCode == 81665115 && str.equals("VIDEO")) {
                    FbUserSession fbUserSession = this.A00;
                    C24750yX.A0G(fbUserSession, 1);
                    C38404IKb c38404IKb2 = new C38404IKb();
                    c38404IKb2.A00 = fbUserSession;
                    c38404IKb2.A01 = reshareHubPreviewModel;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c38404IKb = c38404IKb2;
                }
            } else if (str.equals("PHOTO")) {
                IOJ ioj = new IOJ();
                ioj.A00 = reshareHubPreviewModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c38404IKb = ioj;
            }
            c38404IKb = null;
        } else if (!str.equals("REEL")) {
            c38404IKb = null;
        }
        c2h4A0V.A00(c38404IKb);
        C29X c29xA01 = C61692qy.A01(AbstractC165647oU.A0Q(null, num, num2, 100.0f, zA1b ? 1 : 0), C0RG.A0Y, C2GD.ABSOLUTE, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession2 = this.A00;
        MigColorScheme migColorScheme = this.A02;
        C18O.A1L(fbUserSession2, 1, migColorScheme);
        C24378Bep c24378Bep = new C24378Bep();
        c24378Bep.A00 = fbUserSession2;
        c24378Bep.A02 = reshareHubPreviewModel;
        c24378Bep.A03 = migColorScheme;
        c24378Bep.A01 = CallerContext.A0B("ReshareHubPreviewHeaderComponent");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1H(c24378Bep, c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
