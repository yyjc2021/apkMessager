package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsaction.MuteUnmuteAction;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fm4, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33228Fm4 {
    public static MuteUnmuteAction A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, HRZ hrz, C33901cz c33901cz) {
        C18Q.A0W(context, fbUserSession, threadKey);
        AbstractC93764aE.A14(c33901cz, c0x0, hrz);
        MuteUnmuteAction muteUnmuteAction = new MuteUnmuteAction();
        muteUnmuteAction.A00 = context;
        muteUnmuteAction.A02 = fbUserSession;
        muteUnmuteAction.A07 = threadKey;
        muteUnmuteAction.A08 = threadSummary;
        muteUnmuteAction.A0A = c33901cz;
        muteUnmuteAction.A01 = c0x0;
        muteUnmuteAction.A09 = hrz;
        muteUnmuteAction.A06 = C273318u.A01(context, 66318);
        muteUnmuteAction.A03 = ECG.A0K();
        muteUnmuteAction.A05 = C273318u.A00(100053);
        muteUnmuteAction.A04 = C273518x.A00(100054);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return muteUnmuteAction;
    }
}
