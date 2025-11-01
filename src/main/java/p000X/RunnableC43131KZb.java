package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.KZb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43131KZb implements Runnable {
    public static final String __redex_internal_original_name = "FBIconImpl$get$$inlined$traceRender$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ K4Z A01;
    public final /* synthetic */ InterfaceC44425KwT A02;
    public final /* synthetic */ InterfaceC44426KwU A03;
    public final /* synthetic */ C41797Jnk A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ C03G A06;

    public RunnableC43131KZb(Context context, K4Z k4z, InterfaceC44425KwT interfaceC44425KwT, InterfaceC44426KwU interfaceC44426KwU, C41797Jnk c41797Jnk, String str, C03G c03g) {
        this.A04 = c41797Jnk;
        this.A06 = c03g;
        this.A05 = str;
        this.A03 = interfaceC44426KwU;
        this.A01 = k4z;
        this.A02 = interfaceC44425KwT;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Drawable drawableA0K;
        try {
            C41797Jnk c41797Jnk = this.A04;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "fbicon_get_drawable_string");
            c41797Jnk.A00();
            C03G c03g = this.A06;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            String str = this.A05;
            c03gA0x.element = str;
            InterfaceC44426KwU interfaceC44426KwU = this.A03;
            if (interfaceC44426KwU == EnumC40081Izv.STATE_LIST_DRAWABLE) {
                C03G c03gA0x2 = AbstractC22352AkD.A0x();
                drawableA0K = AbstractC36436HSr.A0K(new KZ9(this.A00, this.A01, this.A02, c41797Jnk, c03gA0x2, c03gA0x), "fbicon_create_state_list_string", c03gA0x2);
            } else {
                K4Z k4z = this.A01;
                if (str == null || str.length() == 0) {
                    k4z.A02.get();
                    str = "___NOT_AN_ICON";
                    c03gA0x.element = "___NOT_AN_ICON";
                }
                if (str == null) {
                    str = StrictModeDI.empty;
                }
                c41797Jnk.A05("get_string_icon_name", str);
                AbstractC36436HSr.A1L(c41797Jnk, interfaceC44426KwU, "get_string_icon_variant");
                InterfaceC44425KwT interfaceC44425KwT = this.A02;
                AbstractC36436HSr.A1L(c41797Jnk, interfaceC44425KwT, "get_string_icon_size");
                C03G c03gA0x3 = AbstractC22352AkD.A0x();
                InterfaceC44424KwS interfaceC44424KwS = (InterfaceC44424KwS) AbstractC36435HSq.A1H(new KYF(k4z, interfaceC44426KwU, c41797Jnk, c03gA0x3, c03gA0x), "fbicon_resolve_icon_name", c03gA0x3);
                if (interfaceC44424KwS != null) {
                    drawableA0K = k4z.A05(this.A00, interfaceC44424KwS, interfaceC44425KwT, interfaceC44426KwU);
                } else {
                    Context context = this.A00;
                    FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
                    C03G c03gA0x4 = AbstractC22352AkD.A0x();
                    drawableA0K = AbstractC36436HSr.A0K(new RunnableC43149KZt(context, fbUserSessionA0M, k4z, interfaceC44425KwT, interfaceC44426KwU, c41797Jnk, c03gA0x4, c03gA0x), "fbicon_get_network_drawable_string", c03gA0x4);
                }
            }
            c03g.element = drawableA0K;
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(this.A04);
            throw th;
        }
    }
}
