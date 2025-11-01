package p000X;

import android.content.Context;
import android.view.GestureDetector;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bd5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24270Bd5 extends C1H4 {
    public FbUserSession A00;
    public C23923BRa A01;
    public CSj A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C27577Cxv c27577Cxv = (C27577Cxv) C272118f.A01(82753);
        C23923BRa c23923BRa = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        Context contextA00 = C41681s6.A00(c41681s6);
        C27245CrJ c27245CrJ = new C27245CrJ(c23923BRa, this, c27577Cxv);
        DFQ dfq = new DFQ();
        dfq.A01 = c27245CrJ;
        dfq.A00 = new GestureDetector(contextA00, new C37216HkY(dfq, 9));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(-16777216), 2)), num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(C61692qy.A01(C61672qw.A00(c29xA00, num2, 100.0f, 0), C0RG.A04, C22690Apq.A01(dfq, 40), 2), C0RG.A0j, new C29707Dx0(15, c27577Cxv, this)), num2, new C29707Dx0(16, c27577Cxv, this));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C27827D8j c27827D8j = C27827D8j.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        Context contextA002 = C41681s6.A00(c41681s62);
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(null, num, 0, C27827D8j.A00(contextA002) | 9221401712017801216L), C0RG.A0C, 0, (c27827D8j.A01(contextA002) - AbstractC81593qX.A04(C18N.A0F(contextA002), 64.0f)) | 9221401712017801216L);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A00;
        CSj cSj = this.A02;
        C23923BRa c23923BRa2 = this.A01;
        AbstractC22360AkL.A0x(1, 2, fbUserSession, cSj, c23923BRa2);
        C9KP c9kp = new C9KP();
        c9kp.A00 = fbUserSession;
        c9kp.A02 = cSj;
        c9kp.A01 = c23923BRa2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c9kp, c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA0Y);
    }
}
