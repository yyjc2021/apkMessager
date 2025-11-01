package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bbd */
/* loaded from: classes6.dex */
public final class C24180Bbd extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public Function0 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C29960E3b.A00(this, 29));
        Object objA00 = C2J4.A00(c479229a, C29222Dp9.A00, new Object[0]);
        C24750yX.A0C(objA00);
        C2GG c2ggA05 = C2GF.A05(c479229a.A06);
        C29X c29x = this.A01;
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c2ggA05, c29x.A00(AbstractC165637oT.A0V(C0RG.A1G, function1A01, 2)));
        c2ggA05.A0t(4.0f);
        c2ggA05.A0G();
        AbstractC22353AkE.A1H(c2ggA05, c479229a, 2132026832);
        c2ggA05.A2P(-1697477);
        c2ggA05.A2T((Drawable) objA00);
        return AbstractC165617oR.A0C(c2ggA05);
    }
}
