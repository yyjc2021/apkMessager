package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BqL */
/* loaded from: classes6.dex */
public final class C25092BqL extends C1H4 {
    public static final CallerContext A09 = CallerContext.A0B("NavigationTabComponent");
    public float A00;
    public float A01;
    public int A02;
    public C1GB A03;
    public InterfaceC22548AnS A04;
    public Float A05;
    public List A06;
    public Function1 A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C120995n2 c120995n2;
        C24750yX.A0G(c479229a, 0);
        List list = this.A06;
        if (list.isEmpty()) {
            return AbstractC22352AkD.A0P();
        }
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        C2JI.A00(c479229a, new C187348rc(11, c479229a, c120855moA00, this), AnonymousClass001.A1Z(this.A02));
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        int i = C18O.A08(context).widthPixels;
        long jA04 = AbstractC22352AkD.A04(this.A00);
        int iA02 = AbstractC165617oR.A02(c479229a, jA04) * 2;
        int iA05 = AbstractC165637oT.A05(c479229a, this.A01) * list.size();
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(42.0d);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
        Integer num2 = C0RG.A00;
        C29X c29xA0U = AbstractC22360AkL.A0U(C61672qw.A00(c29xA00, num2, 100.0f, 0), num, 1);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num3 = C0RG.A01;
        C29X c29xA0T = AbstractC22360AkL.A0T(AbstractC165647oU.A0Q(null, num3, num2, 100.0f, 0), 0, jA04);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (this.A08 || i < iA05 + iA02) {
            C29X c29xA002 = C61672qw.A00(null, num3, 100.0f, 0);
            long jA042 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            C41681s6 c41681s63 = c2h4A0V2.A00;
            AnonymousClass050 anonymousClass050 = c41681s63.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s63);
            AnonymousClass655.A02(anonymousClass655A0Y, list, C29949E2q.A00, new C22608AoS(34, fbUserSessionA08, this, c120855moA00));
            c120995n2 = new C120995n2(c4fk, null, null, null, null, c29xA002, null, AnonymousClass657.A08(c41681s63, c77983jn, AbstractC165617oR.A02(c2h4A0V2, jA042), z), anonymousClass655A0Y.A01, c120855moA00, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
        } else {
            int size = list.size();
            C29X c29xA003 = C61672qw.A00(null, num3, 100.0f, 0);
            long jA043 = AbstractC165617oR.A04();
            C4FK c4fk2 = C120885mr.A0S;
            C41681s6 c41681s64 = c2h4A0V2.A00;
            AnonymousClass050 anonymousClass0502 = c41681s64.A03.A01;
            C77983jn c77983jn2 = anonymousClass0502.A02;
            boolean z2 = anonymousClass0502.A0Y;
            C120895ms c120895ms = new C120895ms(c41681s64);
            C120895ms.A04(c120895ms, list, C29950E2r.A00, new C22608AoS(35, fbUserSessionA08, this, c120855moA00));
            c120995n2 = new C120995n2(c4fk2, null, null, null, null, c29xA003, null, AnonymousClass657.A00(c41681s64, c77983jn2, AbstractC165617oR.A02(c2h4A0V2, jA043), size, z2), c120895ms.A01, c120855moA00, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
        }
        c2h4A0V2.A00(c120995n2);
        AbstractC165627oS.A1H(this.A03, c41681s62, c2h4A0V2, c2h4A0V, c29xA0T);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0U);
    }
}
