package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.plugins.core.nicknames.threadsettingsrow.ThreadSettingsNicknamesRow;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.FjI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33061FjI {
    public static ThreadSettingsNicknamesRow A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C18P.A1I(fbUserSession, context);
        ThreadSettingsNicknamesRow threadSettingsNicknamesRow = new ThreadSettingsNicknamesRow();
        threadSettingsNicknamesRow.A01 = fbUserSession;
        threadSettingsNicknamesRow.A00 = context;
        threadSettingsNicknamesRow.A02 = threadSummary;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsNicknamesRow;
    }
}
