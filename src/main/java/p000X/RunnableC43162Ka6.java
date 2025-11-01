package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Ka6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43162Ka6 implements Runnable {
    public static final String __redex_internal_original_name = "FBIconImpl$get$lambda$21$$inlined$tracePoint$3";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ K4Z A03;
    public final /* synthetic */ InterfaceC44424KwS A04;
    public final /* synthetic */ InterfaceC44425KwT A05;
    public final /* synthetic */ InterfaceC44426KwU A06;
    public final /* synthetic */ C41797Jnk A07;
    public final /* synthetic */ C03G A08;

    public RunnableC43162Ka6(Context context, FbUserSession fbUserSession, K4Z k4z, InterfaceC44424KwS interfaceC44424KwS, InterfaceC44425KwT interfaceC44425KwT, InterfaceC44426KwU interfaceC44426KwU, C41797Jnk c41797Jnk, C03G c03g, int i) {
        this.A07 = c41797Jnk;
        this.A08 = c03g;
        this.A03 = k4z;
        this.A01 = context;
        this.A00 = i;
        this.A04 = interfaceC44424KwS;
        this.A06 = interfaceC44426KwU;
        this.A05 = interfaceC44425KwT;
        this.A02 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A07;
            AbstractC36438HSt.A1M(c41797Jnk, "fbicon_get_cached_drawable");
            C03G c03g = this.A08;
            K4Z k4z = this.A03;
            Context context = this.A01;
            int i = this.A00;
            InterfaceC44424KwS interfaceC44424KwS = this.A04;
            InterfaceC44426KwU interfaceC44426KwU = this.A06;
            InterfaceC44425KwT interfaceC44425KwT = this.A05;
            FbUserSession fbUserSession = this.A02;
            C41797Jnk c41797Jnk2 = new C41797Jnk();
            C03G c03gA0x = AbstractC22352AkD.A0x();
            AbstractC36438HSt.A1K(c41797Jnk, AbstractC36436HSr.A0K(new RunnableC43163Ka7(context, fbUserSession, k4z, interfaceC44424KwS, interfaceC44425KwT, interfaceC44426KwU, c41797Jnk2, c03gA0x, i), "fbicon_get_cached_drawable", c03gA0x), "fbicon_get_cached_drawable", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A07, "fbicon_get_cached_drawable");
            throw th;
        }
    }
}
