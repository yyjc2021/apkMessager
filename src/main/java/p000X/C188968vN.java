package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.8vN */
/* loaded from: classes5.dex */
public final class C188968vN {
    public final Context A02;
    public final C1Ae A03;
    public final C273418w A01 = AbstractC165607oQ.A0J();
    public final C273418w A00 = C273518x.A00(16436);

    public C188968vN(C1Ae c1Ae) {
        this.A03 = c1Ae;
        this.A02 = (Context) AbstractC93744aC.A0f(c1Ae, 66026);
    }

    public static final C84793wt A00(String str) {
        C64352vo c64352vo = new C64352vo(132);
        c64352vo.A0A(str, TraceFieldType.VideoId);
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        c84793wtA00.A04 = 0L;
        c84793wtA00.A0F(false);
        return c84793wtA00;
    }

    public final C85303yD A01(FbUserSession fbUserSession, C84793wt c84793wt, C4LW c4lw, boolean z) {
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wt, 900907473652242L);
        C85303yD c85303yDA03 = c1obA02.A03(c84793wt);
        C273418w.A0J(z ? this.A01 : this.A00, c4lw, c85303yDA03);
        return c85303yDA03;
    }
}
