package p000X;

import android.os.Handler;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.IMy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38479IMy extends C1H4 {
    public View.OnClickListener A00;
    public C09Z A01;
    public InterfaceC44638Kzx A02;
    public InterfaceC44638Kzx A03;
    public List A04;
    public List A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Handler handlerA09 = AnonymousClass001.A09();
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C29Y c29y = C29X.A02;
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A08, "north_star_overflow_menu", 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C09Z c09z = this.A01;
        List list = this.A05;
        C18P.A1J(c09z, list);
        ILN iln = new ILN();
        iln.A01 = c09z;
        iln.A00 = handlerA09;
        iln.A02 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(iln);
        List list2 = this.A04;
        InterfaceC44638Kzx interfaceC44638Kzx = this.A02;
        C18P.A1J(fbUserSessionA0G, list2);
        C38459IMe c38459IMe = new C38459IMe();
        c38459IMe.A02 = fbUserSessionA0G;
        c38459IMe.A01 = c09z;
        c38459IMe.A04 = list2;
        c38459IMe.A03 = interfaceC44638Kzx;
        c38459IMe.A00 = handlerA09;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c38459IMe);
        InterfaceC44638Kzx interfaceC44638Kzx2 = this.A03;
        C24750yX.A0G(interfaceC44638Kzx2, 2);
        ILM ilm = new ILM();
        ilm.A01 = c09z;
        ilm.A02 = interfaceC44638Kzx2;
        ilm.A00 = handlerA09;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(ilm);
        View.OnClickListener onClickListener = this.A00;
        C38402IJz c38402IJz = new C38402IJz();
        c38402IJz.A00 = onClickListener;
        return AbstractC22358AkJ.A0S(c38402IJz, c41681s6, c2h4A0V, c29xA0V);
    }
}
