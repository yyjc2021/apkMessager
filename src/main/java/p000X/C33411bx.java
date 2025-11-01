package p000X;

import android.content.Context;
import android.os.PowerManager;
import android.provider.Settings;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.theme.ThemePreferences$State;
import java.util.HashMap;

/* renamed from: X.1bx */
/* loaded from: classes2.dex */
public final class C33411bx {
    public final C273418w A00 = C273518x.A00(16518);
    public final C273418w A01;
    public final C1Ae A02;

    public C33411bx(C1Ae c1Ae) {
        this.A02 = c1Ae;
        this.A01 = C27791Ba.A00((Context) new C271918d(c1Ae.A00.A00, 66026).get(), 131204);
    }

    public static final HashMap A00(C32371Zp c32371Zp, C33411bx c33411bx, Integer num) {
        String str;
        HashMap map = new HashMap();
        map.put("event", 3 - num.intValue() != 0 ? "initial_app_start" : "system_theme_change");
        ThemePreferences$State themePreferences$State = c32371Zp.A00;
        C24750yX.A0G(themePreferences$State, 0);
        int iOrdinal = themePreferences$State.ordinal();
        switch ((iOrdinal != 2 ? iOrdinal != 0 ? C0RG.A00 : C0RG.A01 : C0RG.A0C).intValue()) {
            case 0:
                str = "light";
                break;
            case 1:
                str = "dark";
                break;
            default:
                str = "system";
                break;
        }
        map.put("current_fb_theme", str);
        map.put("current_os_theme", AbstractC33431bz.A00(AbstractC33421by.A00(c32371Zp.A02())));
        try {
            map.put("is_power_saving", String.valueOf(((PowerManager) c33411bx.A01.A00.get()).isPowerSaveMode()));
        } catch (Exception unused) {
        }
        return map;
    }

    public static final void A01(C32371Zp c32371Zp, C33411bx c33411bx, HashMap map) {
        int i;
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c33411bx.A00.A00.get()), C1OD.A02, "app_theme_preferences");
        if (c62112rgA00.isSampled()) {
            boolean zA05 = c32371Zp.A05();
            if (!zA05) {
                map.put("current_fb_theme", "unsupported");
            }
            String str = (String) map.get("event");
            String str2 = (String) map.get("current_fb_theme");
            String str3 = (String) map.get("current_os_theme");
            if (str == null || str2 == null || str3 == null) {
                return;
            }
            HashMap map2 = new HashMap();
            if (map.containsKey("is_power_saving")) {
                map2.put("is_power_saving", map.get("is_power_saving"));
            }
            boolean z = !zA05;
            HashMap map3 = new HashMap((z ? 18 : 0) + 1);
            try {
                i = Settings.System.getInt(c32371Zp.A06.getContentResolver(), "screen_brightness", -1);
            } catch (NullPointerException e) {
                C18960nH.A0H("ThemePreferences", "error getting int from android provider settings", e);
            }
            float f = i != -1 ? i / 255.0f : -1.0f;
            map3.put("screen_brightness", String.valueOf(f));
            if (z) {
                String str4 = ((FbUserSessionImpl) c32371Zp.A07).A00;
                map3.put("can_use_dark_mode", String.valueOf(c32371Zp.A01));
                map3.put("pass_min_requirements", String.valueOf(C32371Zp.A01(c32371Zp)));
                map3.put("login_id_empty", String.valueOf(str4.length() == 0));
                map3.put("logged_out_enabled", String.valueOf(c32371Zp.A0G));
                map3.put("product", c32371Zp.A08.name());
                map3.put("work_build", String.valueOf(((Boolean) c32371Zp.A09.A00.get()).booleanValue()));
                map3.put("work_gk", String.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314326445007218L)));
                map3.put("force_disabled", String.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314326444941681L)));
            }
            map2.putAll(map3);
            c62112rgA00.A7f("event", str);
            c62112rgA00.A7f("current_fb_theme", str2);
            c62112rgA00.A7f("current_os_theme", str3);
            c62112rgA00.A7f("entry_point", (String) map.get("entry_point"));
            c62112rgA00.A7f("new_fb_theme", (String) map.get("new_fb_theme"));
            c62112rgA00.A7f("new_os_theme", (String) map.get("new_os_theme"));
            if (map2.isEmpty()) {
                map2 = null;
            }
            c62112rgA00.A6Z("extra_logging", map2);
            c62112rgA00.Beo();
        }
    }
}
