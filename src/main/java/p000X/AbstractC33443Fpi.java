package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.threadsettingsrow.IgnoreMessagesThreadSettingsRow;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fpi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33443Fpi {
    public static IgnoreMessagesThreadSettingsRow A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, HPU hpu) {
        C24750yX.A0G(context, 1);
        AbstractC22363AkO.A0u(2, threadKey, c0x0, hpu, fbUserSession);
        IgnoreMessagesThreadSettingsRow ignoreMessagesThreadSettingsRow = new IgnoreMessagesThreadSettingsRow();
        ignoreMessagesThreadSettingsRow.A00 = context;
        ignoreMessagesThreadSettingsRow.A04 = threadKey;
        ignoreMessagesThreadSettingsRow.A05 = threadSummary;
        ignoreMessagesThreadSettingsRow.A01 = c0x0;
        ignoreMessagesThreadSettingsRow.A06 = hpu;
        ignoreMessagesThreadSettingsRow.A02 = fbUserSession;
        ignoreMessagesThreadSettingsRow.A03 = AbstractC22354AkF.A0B();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ignoreMessagesThreadSettingsRow;
    }
}
