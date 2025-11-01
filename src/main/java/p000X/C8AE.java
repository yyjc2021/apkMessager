package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8AE */
/* loaded from: classes5.dex */
public final class C8AE extends C1H4 {
    public final int A00;
    public final C29X A01;
    public final String A02;
    public final String A03;
    public final Function1 A04;
    public final FbUserSession A05;

    @NeverInline
    public C8AE(FbUserSession fbUserSession, C29X c29x, String str, String str2, Function1 function1, int i) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = fbUserSession;
        this.A02 = str;
        this.A00 = i;
        this.A04 = function1;
        this.A03 = str2;
        this.A01 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArr = {new C03R(C2Y9.A00(C53582a8.class), new C53582a8(195771409088126L))};
        C28u c28u = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = new C29X(null, new C61682qx(C0RG.A06, 0, Double.doubleToRawLongBits(7.0d))).A00(this.A01);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C49312Fh c49312FhA05 = C49302Fg.A05(c2h4.A00, 0);
        c49312FhA05.A2S(((InterfaceC77103i2) C272118f.A01(66287)).B1h(AbstractC480329m.A00(c2h4), C82T.A02, this.A02));
        int i = this.A00;
        c49312FhA05.A1J(i);
        c49312FhA05.A19(i);
        c49312FhA05.A1l(new C49332Fj(new C186558qE(this, 7)));
        c2h4.A00(c49312FhA05.A2N());
        return new C2YA(C2H5.A0H(c41681s6, c2h4, c29xA00, null, null, c28u, enumC49622Gn, null, false), null, c03rArr);
    }
}
