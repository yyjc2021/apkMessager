package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.groupkeys.ThreadSettingsGroupKeysRow;
import redex.C$StoreFenceHelper;

/* renamed from: X.MeN, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47214MeN {
    public static ThreadSettingsGroupKeysRow A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(fbUserSession, context, threadKey);
        ThreadSettingsGroupKeysRow threadSettingsGroupKeysRow = new ThreadSettingsGroupKeysRow();
        threadSettingsGroupKeysRow.A01 = fbUserSession;
        threadSettingsGroupKeysRow.A00 = context;
        threadSettingsGroupKeysRow.A02 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsGroupKeysRow;
    }
}
