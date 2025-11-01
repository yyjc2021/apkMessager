package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class K4Z implements CallerContextable {
    public static final C0M4 A08 = C43226KbD.A00(new Kq1(C45821zq.A02, 1), 2);
    public static final String __redex_internal_original_name = "FBIconImpl";
    public LruCache A00;
    public LruCache A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public Object A06;
    public Object A07;

    public static final Drawable A00(Resources resources, FbUserSession fbUserSession, K4Z k4z, InterfaceC44425KwT interfaceC44425KwT, InterfaceC44426KwU interfaceC44426KwU, String str) {
        if (interfaceC44426KwU == EnumC40081Izv.STATE_LIST_DRAWABLE) {
            return new C37139HjA(A00(resources, fbUserSession, k4z, interfaceC44425KwT, EnumC40081Izv.OUTLINE, str), A00(resources, fbUserSession, k4z, interfaceC44425KwT, EnumC40081Izv.FILLED, str));
        }
        Integer numBDQ = interfaceC44426KwU.BDQ();
        if (numBDQ == C0RG.A00) {
            k4z.A02.get();
        }
        C24750yX.A0F(resources);
        C24750yX.A0F(str);
        C24750yX.A0H(resources, 1, str);
        String str2 = C18N.A1X(C1CO.A03(), 72339167808520420L) ? "&is_nucleus_global_rollout_enabled=true" : null;
        k4z.A02.get();
        String strA0Z = str2 != null ? AbstractC10760Rg.A0Z(str2, "") : "";
        C24750yX.A0G(numBDQ, 1);
        float f = resources.getDisplayMetrics().density;
        try {
            String strA0x = C18N.A0x(Locale.US, "%s?set=%s&name=%s&density=%.1f&variant=%s&size=%d", Arrays.copyOf(new Object[]{"https://lookaside.facebook.com/assets/key/", numBDQ.intValue() != 0 ? "meta_brand_design_system_icons_raster" : "facebook_icons", JC9.A00(str, "_", "-"), Float.valueOf(f), JC9.A00(AbstractC93754aD.A0t(interfaceC44426KwU.toString()), "_", "-"), Integer.valueOf(interfaceC44425KwT.BEI())}, 6));
            if (strA0Z != null && strA0Z.length() != 0) {
                strA0x = AbstractC10760Rg.A0Z(strA0x, strA0Z);
            }
            C2FW c2fw = new C2FW(null, (C2DT) k4z.A04.get(), C18N.A14(k4z.A05));
            int iA07 = AbstractC36435HSq.A07(interfaceC44425KwT.BEI() * (resources.getDisplayMetrics().densityDpi / 160.0f));
            c2fw.A0B(iA07, strA0x, iA07, str);
            ((C4KD) A08.get()).A59(c2fw, str, interfaceC44426KwU.toString(), interfaceC44425KwT.BEI());
            return c2fw;
        } catch (NullPointerException e) {
            C18960nH.A08(C41645Jl1.class, "caught float formatting bug with density == %s ", e, String.valueOf(f));
            throw e;
        }
    }

    public Drawable A01(Context context, JWP jwp, EnumC40079Izt enumC40079Izt, EnumC40081Izv enumC40081Izv) {
        AbstractC93764aE.A0j(0, context, enumC40081Izv, enumC40079Izt);
        SY2 sy2 = jwp.A00;
        return sy2 != null ? A05(context, sy2, enumC40079Izt, enumC40081Izv) : A06(context, enumC40079Izt, enumC40081Izv, jwp.A01);
    }

    public final Drawable A02(Context context, InterfaceC44424KwS interfaceC44424KwS) {
        return A05(context, interfaceC44424KwS, EnumC40079Izt.SIZE_16, EnumC40081Izv.FILLED);
    }

    public final Drawable A03(Context context, InterfaceC44424KwS interfaceC44424KwS) {
        return A05(context, interfaceC44424KwS, EnumC40079Izt.SIZE_24, EnumC40081Izv.FILLED);
    }

    public final Drawable A04(Context context, InterfaceC44424KwS interfaceC44424KwS) {
        return A05(context, interfaceC44424KwS, EnumC40079Izt.SIZE_24, EnumC40081Izv.OUTLINE);
    }

    public Drawable A05(Context context, InterfaceC44424KwS interfaceC44424KwS, InterfaceC44425KwT interfaceC44425KwT, InterfaceC44426KwU interfaceC44426KwU) {
        C24750yX.A0G(context, 0);
        C18Q.A0W(interfaceC44424KwS, interfaceC44426KwU, interfaceC44425KwT);
        C41797Jnk c41797Jnk = new C41797Jnk();
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return AbstractC36436HSr.A0K(new RunnableC43132KZc(context, this, interfaceC44424KwS, interfaceC44425KwT, interfaceC44426KwU, c41797Jnk, c03gA0x), "fbicon_get_drawable", c03gA0x);
    }

    public Drawable A06(Context context, InterfaceC44425KwT interfaceC44425KwT, InterfaceC44426KwU interfaceC44426KwU, String str) {
        C41797Jnk c41797JnkA0d = AbstractC36438HSt.A0d(context);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return AbstractC36436HSr.A0K(new RunnableC43131KZb(context, this, interfaceC44425KwT, interfaceC44426KwU, c41797JnkA0d, str, c03gA0x), "fbicon_get_drawable_string", c03gA0x);
    }
}
