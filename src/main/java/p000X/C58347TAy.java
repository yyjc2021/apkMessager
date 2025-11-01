package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.TAy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58347TAy {
    public JKT A00;

    public static C58347TAy A00(FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2) {
        JKT jkt = (JKT) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_messagelist_inlinevideoplayer_logging_ThreadInlineVideoPlayerLoggingInterfaceSpec", "All", new Object[]{fbUserSession, threadKey, str, str2});
        C58347TAy c58347TAy = new C58347TAy();
        c58347TAy.A00 = jkt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58347TAy;
    }
}
