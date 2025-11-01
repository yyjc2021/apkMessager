package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.plugins.threadsettings.videocalling.RtcVideoActionButton;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.MeZ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47226MeZ {
    public static RtcVideoActionButton A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, HRZ hrz, User user) {
        C18Q.A0W(context, fbUserSession, threadKey);
        C24750yX.A0G(hrz, 6);
        RtcVideoActionButton rtcVideoActionButton = new RtcVideoActionButton();
        rtcVideoActionButton.A00 = context;
        rtcVideoActionButton.A01 = fbUserSession;
        rtcVideoActionButton.A02 = threadKey;
        rtcVideoActionButton.A03 = threadSummary;
        rtcVideoActionButton.A05 = user;
        rtcVideoActionButton.A04 = hrz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rtcVideoActionButton;
    }
}
