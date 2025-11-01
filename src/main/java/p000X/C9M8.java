package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.9M8 */
/* loaded from: classes5.dex */
public final class C9M8 extends C1H4 {
    public Drawable A00;
    public EnumC142696ls A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public String A04;
    public String A05;
    public String A06;
    public Function0 A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C26T c26tA0Y;
        String str;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        float[] fArrA00 = new C167377sO(C41681s6.A00(c41681s6)).A00(14);
        AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c41681s6);
        anonymousClass837A05.A2R(this.A03);
        FbUserSession fbUserSession = this.A02;
        String str2 = this.A06;
        if (str2 == null || (str = this.A04) == null) {
            c26tA0Y = null;
        } else {
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61692qy.A01(C61692qy.A01(AbstractC165637oT.A0U(null, str2, 0), C0RG.A01, "android.widget.ImageView", 0), C0RG.A0j, Integer.valueOf(EnumC49692Gu.A06.asInt), 0).A00(C61692qy.A01(null, C0RG.A00, this.A00, 2));
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            MigColorScheme migColorScheme = this.A03;
            EnumC142696ls enumC142696ls = this.A01;
            String str3 = this.A05;
            EnumC188648up enumC188648up = EnumC188648up.A02;
            long jA0G = AbstractC165627oS.A0G();
            C29X c29xA002 = C61682qx.A00(C61682qx.A00(null, C0RG.A0H, 0, jA0G), C0RG.A06, 0, jA0G);
            C24750yX.A0G(fbUserSession, 1);
            C24750yX.A0G(migColorScheme, 2);
            C9M7 c9m7 = new C9M7();
            c9m7.A01 = fbUserSession;
            c9m7.A03 = migColorScheme;
            c9m7.A06 = str;
            c9m7.A05 = str2;
            c9m7.A00 = enumC142696ls;
            c9m7.A07 = str3;
            c9m7.A04 = enumC188648up;
            c9m7.A02 = c29xA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26tA0Y = AbstractC165607oQ.A0Y(c9m7, c41681s6, c2h4A0V, c29xA00);
        }
        anonymousClass837A05.A2Q(c26tA0Y);
        AnonymousClass835 anonymousClass835A2N = anonymousClass837A05.A2N();
        C29Y c29y2 = C29X.A02;
        return new C169417vu(anonymousClass835A2N, AbstractC165637oT.A0T(null, C0RG.A1G, new C22399Akz(this, 47)), fArrA00);
    }
}
