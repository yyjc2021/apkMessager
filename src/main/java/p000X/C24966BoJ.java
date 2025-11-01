package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BoJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24966BoJ extends C1H4 {
    public static final CallerContext A04 = CallerContext.A0B("AvatarDetailEnvironmentsList");
    public String A00;
    public String A01;
    public List A02;
    public Function1 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA05 = AbstractC272018e.A05(82646);
        C53F c53f = (C53F) C2J4.A00(c479229a, new C22396Akw(c479229a, 21), new Object[0]);
        C1287664v c1287664v = (C1287664v) C2J4.A00(c479229a, new C22396Akw(c479229a, 22), new Object[0]);
        long jA05 = AbstractC165617oR.A05();
        C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA05);
        long jA08 = AbstractC22358AkJ.A08();
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, c2h6A0f, AbstractC22352AkD.A0f(jA08), AbstractC22352AkD.A0f(jA08));
        C29Y c29y = C29X.A02;
        C29X c29xA0G = AbstractC22362AkN.A0G(null, 16.0d, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s6, c29xA0G, EnumC51922Rv.LOCAL, this.A01);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        for (C22455Alv c22455Alv : this.A02) {
            String str = c22455Alv.A05;
            C53E c53eA06 = C53C.A06(c41681s6);
            c53eA06.A2P((Uri) c22455Alv.A03);
            C29X c29xA0P = AbstractC165647oU.A0P(null, C0RG.A00, 0, AbstractC22357AkI.A07());
            String str2 = c22455Alv.A04;
            if (str2 != null) {
                c29xA0P = AbstractC165637oT.A0U(c29xA0P, str2, 0);
            }
            AbstractC49322Fi.A00(c53eA06, C61682qx.A00(AbstractC22360AkL.A0W(c29xA0P, new C22732Aqe(2, c22455Alv, this, objA05), 2), C0RG.A0I, 0, jA05));
            c53eA06.A2T(A04);
            c53eA06.A2R(c53f);
            C1287664v c1287664v2 = null;
            if (C24750yX.areEqual(str, this.A00)) {
                c1287664v2 = c1287664v;
            }
            c53eA06.A1U(c1287664v2);
            c120905mt.A02(AbstractC22352AkD.A0F(c53eA06), str);
        }
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0X, null, AnonymousClass657.A07(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), c120905mt, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
