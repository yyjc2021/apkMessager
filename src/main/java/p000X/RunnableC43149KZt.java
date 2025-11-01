package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.KZt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43149KZt implements Runnable {
    public static final String __redex_internal_original_name = "FBIconImpl$get$lambda$14$$inlined$tracePoint$3";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ K4Z A02;
    public final /* synthetic */ InterfaceC44425KwT A03;
    public final /* synthetic */ InterfaceC44426KwU A04;
    public final /* synthetic */ C41797Jnk A05;
    public final /* synthetic */ C03G A06;
    public final /* synthetic */ C03G A07;

    public RunnableC43149KZt(Context context, FbUserSession fbUserSession, K4Z k4z, InterfaceC44425KwT interfaceC44425KwT, InterfaceC44426KwU interfaceC44426KwU, C41797Jnk c41797Jnk, C03G c03g, C03G c03g2) {
        this.A05 = c41797Jnk;
        this.A07 = c03g;
        this.A02 = k4z;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A06 = c03g2;
        this.A04 = interfaceC44426KwU;
        this.A03 = interfaceC44425KwT;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A05;
            AbstractC36438HSt.A1M(c41797Jnk, "fbicon_get_network_drawable_string");
            C03G c03g = this.A07;
            K4Z k4z = this.A02;
            FbUserSession fbUserSession = this.A01;
            Context context = this.A00;
            String str = (String) this.A06.element;
            InterfaceC44426KwU interfaceC44426KwU = this.A04;
            InterfaceC44425KwT interfaceC44425KwT = this.A03;
            C24750yX.A0G(fbUserSession, 0);
            AbstractC36438HSt.A1K(c41797Jnk, K4Z.A00(context.getResources(), fbUserSession, k4z, interfaceC44425KwT, interfaceC44426KwU, str), "fbicon_get_network_drawable_string", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A05, "fbicon_get_network_drawable_string");
            throw th;
        }
    }
}
