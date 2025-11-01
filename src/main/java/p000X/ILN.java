package p000X;

import android.os.Handler;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ILN extends C1H4 {
    public Handler A00;
    public C09Z A01;
    public List A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0J(C61682qx.A00(null, C0RG.A0A, zA1b ? 1 : 0, jA0G), 100.0d, zA1b ? 1 : 0), C0RG.A08, "north_star_overflow_menu_hscroll", 2);
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, AbstractC22352AkD.A0f(jA0G), AbstractC22352AkD.A0f(jA0G), AbstractC22352AkD.A0f(jA0G));
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        for (InterfaceC44638Kzx interfaceC44638Kzx : this.A02) {
            C09Z c09z = this.A01;
            Handler handler = this.A00;
            AbstractC22360AkL.A0x(1, 2, interfaceC44638Kzx, c09z, handler);
            C38530IOx c38530IOx = new C38530IOx();
            c38530IOx.A02 = interfaceC44638Kzx;
            c38530IOx.A01 = c09z;
            c38530IOx.A00 = handler;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c120905mt.A02(c38530IOx, interfaceC44638Kzx);
        }
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA01, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), c120905mt, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b);
    }
}
