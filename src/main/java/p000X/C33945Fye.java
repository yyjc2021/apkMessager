package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fye, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33945Fye {
    public C33679Fth A00;

    @NeverInline
    public static C33945Fye A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC30126E9m interfaceC30126E9m, HPU hpu, InterfaceC30127E9n interfaceC30127E9n) {
        C33679Fth c33679Fth = (C33679Fth) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_rowclick_XappRowClickHandlerInterfaceSpec", "All", new Object[]{context, threadKey, c0x0, hpu, interfaceC30126E9m, interfaceC30127E9n, fbUserSession});
        C33945Fye c33945Fye = new C33945Fye();
        c33945Fye.A00 = c33679Fth;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c33945Fye;
    }
}
