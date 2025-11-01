package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IMB extends C1H4 {
    public View.OnClickListener A00;
    public C09Z A01;
    public FbUserSession A02;
    public List A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, zA1b ? 1 : 0, AbstractC165627oS.A0G());
        C41681s6 c41681s6 = c479229a.A06;
        C26T c26tA0Q = C2H5.A0Q(c41681s6, c29xA00);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        AnonymousClass655.A00(c26tA0Q, anonymousClass655A0Y, null, zA1b);
        for (InterfaceC44638Kzx interfaceC44638Kzx : this.A03) {
            if (interfaceC44638Kzx instanceof C49087NgJ) {
                IOF iof = new IOF();
                iof.A00 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AnonymousClass655.A00(iof, anonymousClass655A0Y, interfaceC44638Kzx, zA1b);
            } else {
                C09Z c09z = this.A01;
                C18P.A1I(c09z, interfaceC44638Kzx);
                C38510IOd c38510IOd = new C38510IOd();
                c38510IOd.A00 = c09z;
                c38510IOd.A01 = interfaceC44638Kzx;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AnonymousClass655.A00(c38510IOd, anonymousClass655A0Y, interfaceC44638Kzx, zA1b);
            }
        }
        AnonymousClass655.A00(c26tA0Q, anonymousClass655A0Y, null, zA1b);
        c2h4A0V.A00(new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A05(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b));
        FbUserSession fbUserSession = this.A02;
        View.OnClickListener onClickListener = this.A00;
        C24750yX.A0G(fbUserSession, 1);
        ILO ilo = new ILO();
        ilo.A01 = fbUserSession;
        ilo.A00 = onClickListener;
        ilo.A02 = zA1b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0H(ilo, c41681s6, c2h4A0V);
    }
}
