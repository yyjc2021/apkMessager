package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.7XY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7XY {
    public C47695Mmf A00;

    public static C7XY A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, C62082rd c62082rd, ThreadKey threadKey, EBH ebh, InterfaceC164637mW interfaceC164637mW) {
        C47695Mmf c47695Mmf = (C47695Mmf) C1Y5.A00("com_facebook_messaging_msys_thread_plugins_interfaces_banner_actionhandler_ThreadViewBannerActionHandlerInterfaceSpec", "All", new Object[]{context, threadKey, c62082rd, interfaceC164637mW, fbUserSession, ebh, c0x0});
        C7XY c7xy = new C7XY();
        c7xy.A00 = c47695Mmf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7xy;
    }
}
