package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsrow.mute.ThreadSettingsMuteRow;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fm6, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33230Fm6 {
    public static ThreadSettingsMuteRow A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, User user, C33901cz c33901cz) {
        AbstractC22363AkO.A1U(context, fbUserSession, threadKey, c0x0);
        C24750yX.A0G(c33901cz, 6);
        ThreadSettingsMuteRow threadSettingsMuteRow = new ThreadSettingsMuteRow();
        threadSettingsMuteRow.A00 = context;
        threadSettingsMuteRow.A02 = fbUserSession;
        threadSettingsMuteRow.A06 = threadKey;
        threadSettingsMuteRow.A01 = c0x0;
        threadSettingsMuteRow.A07 = threadSummary;
        threadSettingsMuteRow.A09 = c33901cz;
        threadSettingsMuteRow.A08 = user;
        threadSettingsMuteRow.A03 = C273518x.A00(100054);
        threadSettingsMuteRow.A04 = C273318u.A00(100053);
        threadSettingsMuteRow.A05 = C273318u.A01(context, 66318);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsMuteRow;
    }
}
