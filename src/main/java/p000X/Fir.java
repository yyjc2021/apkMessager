package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.bumpedthreads.threadsettingsunbumprow.ThreadSettingsUnbumpRow;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class Fir {
    public static ThreadSettingsUnbumpRow A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C18P.A1I(context, fbUserSession);
        ThreadSettingsUnbumpRow threadSettingsUnbumpRow = new ThreadSettingsUnbumpRow();
        threadSettingsUnbumpRow.A00 = context;
        threadSettingsUnbumpRow.A01 = fbUserSession;
        threadSettingsUnbumpRow.A08 = threadSummary;
        threadSettingsUnbumpRow.A05 = AbstractC29061Hl.A02(fbUserSession, 65699);
        threadSettingsUnbumpRow.A03 = AbstractC165607oQ.A0J();
        threadSettingsUnbumpRow.A04 = AbstractC22354AkF.A0S();
        threadSettingsUnbumpRow.A07 = AbstractC22354AkF.A0J();
        threadSettingsUnbumpRow.A06 = C273518x.A00(163937);
        threadSettingsUnbumpRow.A02 = AbstractC22354AkF.A0I();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsUnbumpRow;
    }
}
