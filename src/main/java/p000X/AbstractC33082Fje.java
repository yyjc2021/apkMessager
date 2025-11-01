package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.plugins.threadsettings.addfriend.ThreadSettingsAddFriendButton;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fje, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33082Fje {
    public static ThreadSettingsAddFriendButton A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        AbstractC93764aE.A0k(1, context, fbUserSession, c0x0);
        ThreadSettingsAddFriendButton threadSettingsAddFriendButton = new ThreadSettingsAddFriendButton();
        threadSettingsAddFriendButton.A00 = context;
        threadSettingsAddFriendButton.A09 = user;
        threadSettingsAddFriendButton.A02 = fbUserSession;
        threadSettingsAddFriendButton.A01 = c0x0;
        threadSettingsAddFriendButton.A08 = threadSummary;
        threadSettingsAddFriendButton.A04 = C273318u.A00(82505);
        threadSettingsAddFriendButton.A05 = C273518x.A00(69402);
        threadSettingsAddFriendButton.A03 = C273518x.A00(66944);
        threadSettingsAddFriendButton.A07 = (C5TV) C1C7.A05(fbUserSession, 49281);
        threadSettingsAddFriendButton.A06 = ECG.A0H();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsAddFriendButton;
    }
}
