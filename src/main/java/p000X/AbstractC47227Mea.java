package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.plugins.threadsettings.voip.RtcVoipActionButton;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mea, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47227Mea {
    public static RtcVoipActionButton A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, HRZ hrz, User user) {
        C18Q.A0W(context, fbUserSession, threadKey);
        C24750yX.A0G(hrz, 6);
        RtcVoipActionButton rtcVoipActionButton = new RtcVoipActionButton();
        rtcVoipActionButton.A00 = context;
        rtcVoipActionButton.A01 = fbUserSession;
        rtcVoipActionButton.A02 = threadKey;
        rtcVoipActionButton.A03 = threadSummary;
        rtcVoipActionButton.A05 = user;
        rtcVoipActionButton.A04 = hrz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rtcVoipActionButton;
    }
}
