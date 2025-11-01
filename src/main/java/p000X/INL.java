package p000X;

import android.content.Context;
import android.view.GestureDetector;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class INL extends C1H4 {
    public GestureDetector A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public PlayerOrigin A03;
    public InterfaceC22232AiA A04;
    public C6J9 A05;
    public C6IC A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iA00 = AbstractC22359AkK.A00(c479229a, new C29680DwZ(c479229a, 21), AbstractC22352AkD.A1b(c479229a));
        C6J9 c6j9 = this.A05;
        double d = c6j9.A00;
        int iA002 = AbstractC22359AkK.A00(c479229a, new C22457Alx(iA00, 17, this), new Object[]{Double.valueOf(d)});
        C41681s6 c41681s6 = c479229a.A06;
        C88Z c88zA05 = C88Y.A05(c41681s6);
        c88zA05.A2Q(c6j9.A01);
        c88zA05.A2T(C39097IgU.A01);
        c88zA05.A2S(this.A03);
        c88zA05.A2W(false);
        c88zA05.A2V(true);
        FbUserSession fbUserSession = this.A01;
        boolean z = !C18N.A1X(C1CO.A08(), 36320455364133254L);
        C88Y c88y = c88zA05.A01;
        c88y.A0W = z;
        Context contextA00 = C41681s6.A00(c41681s6);
        ThreadKey threadKey = this.A02;
        C24750yX.A0G(fbUserSession, 2);
        KHF khf = new KHF();
        khf.A00 = fbUserSession;
        khf.A05 = threadKey;
        khf.A02 = C27791Ba.A00(contextA00, 115011);
        khf.A04 = AbstractC29061Hl.A02(fbUserSession, 82955);
        C27791Ba.A00(contextA00, 83301);
        khf.A01 = C27791Ba.A00(contextA00, 115015);
        khf.A03 = C273318u.A00(115022);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c88y.A0M = C24750yX.A07(khf);
        c88zA05.A2R(C6I3.A09);
        c88zA05.A2U(c6j9);
        c88y.A0E = this.A04;
        c88zA05.A2P((float) d);
        c88zA05.A1i(AbstractC165607oQ.A0b(new C22554AnZ(this, 45)));
        c88y.A0G = this.A06;
        C88Y c88yA2N = c88zA05.A2N();
        if (!C18N.A1X(C1CO.A08(), 36320455364264328L)) {
            return c88yA2N;
        }
        C29Y c29y = C29X.A02;
        return C2H5.A0F(c41681s6, AbstractC22360AkL.A0O(c88yA2N, c41681s6), AbstractC36438HSt.A0i(C61682qx.A00(null, C0RG.A00, 0, iA00 | 9221401712017801216L), 0, iA002 | 9221401712017801216L));
    }
}
