package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BfL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24410BfL extends C1H4 {
    public MigColorScheme A00;
    public Function0 A01;
    public Function1 A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C93934aX c93934aXA05 = C93914aV.A05(AbstractC22352AkD.A0N(c479229a));
        MigColorScheme migColorScheme = this.A00;
        c93934aXA05.A2T(migColorScheme);
        AbstractC22354AkF.A1W(c93934aXA05, c479229a, 2132027528);
        c93934aXA05.A2b(true);
        c93934aXA05.A15(0);
        c93934aXA05.A2a(false);
        c93934aXA05.A2Q();
        c93934aXA05.A2V(new C28262DSi(this.A01, 11));
        C114015Wm c114015WmA0m = null;
        if (!this.A03) {
            int i = AbstractC93944aY.A00;
            C141436jZ c141436jZ = new C141436jZ(null);
            c141436jZ.A00(migColorScheme);
            c141436jZ.A00 = C01903.fb_ic_dots_3_horizontal_24;
            c114015WmA0m = AbstractC22354AkF.A0m(new C28949DjP(this.A02), c141436jZ);
        }
        c93934aXA05.A2W(c114015WmA0m);
        return c93934aXA05.A2N();
    }
}
