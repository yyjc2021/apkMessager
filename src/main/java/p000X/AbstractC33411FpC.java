package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.typingindicatorcontrol.plugins.core.threadsettingsrow.ThreadSettingsTypingIndicatorRow;
import redex.C$StoreFenceHelper;

/* renamed from: X.FpC, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33411FpC {
    public static ThreadSettingsTypingIndicatorRow A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C18P.A1I(fbUserSession, context);
        ThreadSettingsTypingIndicatorRow threadSettingsTypingIndicatorRow = new ThreadSettingsTypingIndicatorRow();
        threadSettingsTypingIndicatorRow.A01 = fbUserSession;
        threadSettingsTypingIndicatorRow.A00 = context;
        threadSettingsTypingIndicatorRow.A02 = threadSummary;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsTypingIndicatorRow;
    }
}
