package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.IMe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38459IMe extends C1H4 {
    public Handler A00;
    public C09Z A01;
    public FbUserSession A02;
    public InterfaceC44638Kzx A03;
    public List A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C62O c62oA0T = AbstractC22353AkE.A0T();
        AbstractC36436HSr.A0x(AbstractC480329m.A00(c479229a), c62oA0T, EnumC41571rt.A0I, C41601rw.A02);
        c62oA0T.setCornerRadius(AbstractC81593qX.A01());
        C29Y c29y = C29X.A02;
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(AbstractC22362AkN.A0Z(C61682qx.A00(null, C0RG.A07, 0, jA0B), AbstractC22353AkE.A0n(0, AbstractC165627oS.A0G()), 0, jA0B), C0RG.A00, c62oA0T, 2), C0RG.A08, "north_star_overflow_menu_consideration_feature_list", 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        for (InterfaceC44638Kzx interfaceC44638Kzx : this.A04) {
            C09Z c09z = this.A01;
            Handler handler = this.A00;
            AbstractC22360AkL.A0x(1, 2, interfaceC44638Kzx, c09z, handler);
            ILK ilk = new ILK();
            ilk.A02 = interfaceC44638Kzx;
            ilk.A01 = c09z;
            ilk.A00 = handler;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(ilk);
        }
        InterfaceC44638Kzx interfaceC44638Kzx2 = this.A03;
        if (interfaceC44638Kzx2 != null) {
            C49086NgH c49086NgH = (C49086NgH) interfaceC44638Kzx2;
            C09Z c09z2 = this.A01;
            Handler handler2 = this.A00;
            AbstractC22360AkL.A0x(1, 2, c49086NgH, c09z2, handler2);
            ILL ill = new ILL();
            ill.A02 = c49086NgH;
            ill.A01 = c09z2;
            ill.A00 = handler2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(ill);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
