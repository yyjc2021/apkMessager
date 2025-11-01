package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fy1, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33912Fy1 {
    public C33672Fta A00;

    public static C33912Fy1 A00(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, InterfaceC36308HNj interfaceC36308HNj, String str) {
        C33672Fta c33672Fta = (C33672Fta) C1Y5.A00("com_facebook_messaging_settings_plugins_interfaces_mesettings_settingsitem_MeSettingsItemInterfaceSpec", str, new Object[]{context, interfaceC36308HNj, c0x0, interfaceC875145m, fbUserSession, lifecycleOwner});
        C33912Fy1 c33912Fy1 = new C33912Fy1();
        c33912Fy1.A00 = c33672Fta;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c33912Fy1;
    }
}
