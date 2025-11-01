package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.KZc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43132KZc implements Runnable {
    public static final String __redex_internal_original_name = "FBIconImpl$get$$inlined$traceRender$2";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ K4Z A01;
    public final /* synthetic */ InterfaceC44424KwS A02;
    public final /* synthetic */ InterfaceC44425KwT A03;
    public final /* synthetic */ InterfaceC44426KwU A04;
    public final /* synthetic */ C41797Jnk A05;
    public final /* synthetic */ C03G A06;

    public RunnableC43132KZc(Context context, K4Z k4z, InterfaceC44424KwS interfaceC44424KwS, InterfaceC44425KwT interfaceC44425KwT, InterfaceC44426KwU interfaceC44426KwU, C41797Jnk c41797Jnk, C03G c03g) {
        this.A05 = c41797Jnk;
        this.A06 = c03g;
        this.A04 = interfaceC44426KwU;
        this.A01 = k4z;
        this.A02 = interfaceC44424KwS;
        this.A00 = context;
        this.A03 = interfaceC44425KwT;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Drawable drawableA0K;
        try {
            C41797Jnk c41797Jnk = this.A05;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "fbicon_get_drawable");
            c41797Jnk.A00();
            C03G c03g = this.A06;
            InterfaceC44426KwU interfaceC44426KwU = this.A04;
            if (interfaceC44426KwU == EnumC40081Izv.STATE_LIST_DRAWABLE) {
                C03G c03gA0x = AbstractC22352AkD.A0x();
                drawableA0K = AbstractC36436HSr.A0K(new KZA(this.A00, this.A01, this.A02, this.A03, c41797Jnk, c03gA0x), "fbicon_create_state_list", c03gA0x);
            } else {
                K4Z k4z = this.A01;
                InterfaceC44424KwS interfaceC44424KwS = this.A02;
                if (interfaceC44424KwS.ordinal() == 0) {
                    k4z.A02.get();
                    drawableA0K = k4z.A06(this.A00, this.A03, interfaceC44426KwU, "___NOT_AN_ICON");
                } else {
                    AbstractC36436HSr.A1L(c41797Jnk, interfaceC44424KwS, "get_iconset_icon_name");
                    AbstractC36436HSr.A1L(c41797Jnk, interfaceC44426KwU, "get_iconset_icon_variant");
                    InterfaceC44425KwT interfaceC44425KwT = this.A03;
                    AbstractC36436HSr.A1L(c41797Jnk, interfaceC44425KwT, "get_iconset_icon_size");
                    Context context = this.A00;
                    FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
                    C03G c03gA0x2 = AbstractC22352AkD.A0x();
                    int iA01 = AnonymousClass001.A01(AbstractC36435HSq.A1H(new RunnableC43133KZd(context, k4z, interfaceC44424KwS, interfaceC44425KwT, interfaceC44426KwU, c41797Jnk, c03gA0x2), "fbicon_get_resource_id", c03gA0x2));
                    if (iA01 == 0) {
                        drawableA0K = null;
                    } else if (C18N.A1X(C1CO.A03(), 72339167812518144L)) {
                        C03G c03gA0x3 = AbstractC22352AkD.A0x();
                        drawableA0K = AbstractC36436HSr.A0K(new RunnableC43162Ka6(context, fbUserSessionA0M, k4z, interfaceC44424KwS, interfaceC44425KwT, interfaceC44426KwU, c41797Jnk, c03gA0x3, iA01), "fbicon_get_cached_drawable", c03gA0x3);
                    } else {
                        c41797Jnk.A05("get_iconset_cache_result", "disabled");
                        C03G c03gA0x4 = AbstractC22352AkD.A0x();
                        Drawable drawableA0K2 = AbstractC36436HSr.A0K(new KXN(context, c41797Jnk, c03gA0x4, iA01), "fbicon_context_compat_get_drawable", c03gA0x4);
                        C03G c03gA0x5 = AbstractC22352AkD.A0x();
                        drawableA0K = AbstractC36436HSr.A0K(new KW0(drawableA0K2, c41797Jnk, c03gA0x5), "fbicon_unwrap_drawable", c03gA0x5);
                    }
                    String string = interfaceC44424KwS.toString();
                    if (drawableA0K == null) {
                        AbstractC056702i.A00();
                        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) C273318u.A05(context, 65552));
                        C03G c03gA0x6 = AbstractC22352AkD.A0x();
                        drawableA0K = AbstractC36436HSr.A0K(new RunnableC43150KZu(context, fbUserSessionA06, k4z, interfaceC44425KwT, interfaceC44426KwU, c41797Jnk, string, c03gA0x6), "fbicon_get_network_drawable", c03gA0x6);
                    } else {
                        ((C4KD) K4Z.A08.get()).A59(drawableA0K, interfaceC44424KwS.toString(), interfaceC44426KwU.toString(), interfaceC44425KwT.BEI());
                    }
                }
            }
            c03g.element = drawableA0K;
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(this.A05);
            throw th;
        }
    }
}
