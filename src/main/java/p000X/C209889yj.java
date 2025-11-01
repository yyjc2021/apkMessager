package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.composer.plugin.extensions.events.ActivateExtension;
import com.facebook.messaging.polling.PollingInputParams;

/* renamed from: X.9yj */
/* loaded from: classes5.dex */
public final class C209889yj {
    public static final void A00(FbUserSession fbUserSession, ThreadKey threadKey, C4H5 c4h5, String str, String str2) {
        C2N6.A07(threadKey, "threadKey");
        PollingInputParams pollingInputParams = new PollingInputParams(EnumC198449Za.VIEW_POLL_ADMIN_MSG, threadKey, null, str, str2, false);
        c4h5.ARf(new ActivateExtension(GPQ.A01(threadKey, pollingInputParams)));
        TTy tTy = (TTy) AbstractC272018e.A05(163932);
        boolean zA11 = threadKey.A11();
        EnumC198449Za enumC198449Za = pollingInputParams.A00;
        if (zA11) {
            tTy.A04(enumC198449Za, fbUserSession, threadKey, str);
        } else {
            tTy.A05(enumC198449Za, fbUserSession, threadKey, str);
        }
    }
}
