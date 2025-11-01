package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.bumpedthreads.threadsettingsbumprow.ThreadSettingsBumpRow;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class Fiq {
    public static ThreadSettingsBumpRow A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C18P.A1I(context, fbUserSession);
        ThreadSettingsBumpRow threadSettingsBumpRow = new ThreadSettingsBumpRow();
        threadSettingsBumpRow.A00 = context;
        threadSettingsBumpRow.A01 = fbUserSession;
        threadSettingsBumpRow.A06 = threadSummary;
        threadSettingsBumpRow.A03 = AbstractC165607oQ.A0J();
        threadSettingsBumpRow.A04 = AbstractC22354AkF.A0S();
        threadSettingsBumpRow.A05 = C273518x.A00(163937);
        threadSettingsBumpRow.A02 = AbstractC22354AkF.A0I();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsBumpRow;
    }
}
