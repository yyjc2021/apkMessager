package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bhr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24566Bhr extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public List A02;
    public Function1 A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c120995n2;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0K = AbstractC22362AkN.A0K(C61682qx.A00(null, C0RG.A0C, zA1b ? 1 : 0, Double.doubleToRawLongBits(300.0d)), AbstractC165607oQ.A02(EnumC45451zD.A06), zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A04) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C29X c29xA0J = AbstractC22361AkM.A0J(null, 50.0d, zA1b ? 1 : 0);
            C1071951t c1071951tA05 = C1071851s.A05(c2h4A0V2.A00, zA1b ? 1 : 0);
            AbstractC49322Fi.A00(c1071951tA05, c29xA0J);
            c1071951tA05.A0D();
            C1071851s c1071851s = c1071951tA05.A01;
            C24750yX.A0C(c1071851s);
            c2h4A0V2.A00(c1071851s);
            c120995n2 = C2H5.A0S(c41681s62, c2h4A0V2);
        } else {
            Object objA06 = AbstractC29061Hl.A06(this.A00, 16670);
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            C41681s6 c41681s63 = c2h4A0V.A00;
            AnonymousClass050 anonymousClass050 = c41681s63.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s63);
            AnonymousClass655.A02(anonymousClass655A0Y, this.A02, E2N.A00, new C22449Alp(48, objA06, this));
            c120995n2 = new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A06(c41681s63, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b);
        }
        return AbstractC22355AkG.A0I(c120995n2, c41681s6, c2h4A0V, c29xA0K);
    }
}
