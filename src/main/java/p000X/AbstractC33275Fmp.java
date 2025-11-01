package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.plugins.threadsettings.calloptions.RtcCallOptionsActionButton;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fmp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33275Fmp {
    public static RtcCallOptionsActionButton A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, User user, Capabilities capabilities) {
        C18Q.A0W(context, fbUserSession, threadKey);
        C24750yX.A0G(capabilities, 6);
        RtcCallOptionsActionButton rtcCallOptionsActionButton = new RtcCallOptionsActionButton();
        rtcCallOptionsActionButton.A00 = context;
        rtcCallOptionsActionButton.A01 = fbUserSession;
        rtcCallOptionsActionButton.A04 = threadKey;
        rtcCallOptionsActionButton.A05 = threadSummary;
        rtcCallOptionsActionButton.A06 = user;
        rtcCallOptionsActionButton.A07 = capabilities;
        rtcCallOptionsActionButton.A02 = C273318u.A00(66084);
        rtcCallOptionsActionButton.A03 = C273318u.A00(66873);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rtcCallOptionsActionButton;
    }
}
