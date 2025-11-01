package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6r5 */
/* loaded from: classes4.dex */
public final class C145676r5 {
    public final Context A00;
    public final C0M4 A01;
    public final C1Ae A02;

    public C145676r5(C1Ae c1Ae) {
        this.A02 = c1Ae;
        Context context = (Context) AbstractC272018e.A09(c1Ae.A00.A00, 66026);
        this.A00 = context;
        this.A01 = C27791Ba.A00(context, 68048);
    }

    public final void A00(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 1);
        C64352vo c64352vo = new C64352vo(67);
        c64352vo.A08("thread_id", str);
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        c84793wtA00.A07 = new C53582a8(651556545429224L);
        c1obA02.A03(c84793wtA00);
    }
}
