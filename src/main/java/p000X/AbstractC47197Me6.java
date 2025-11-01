package p000X;

import android.content.Context;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsrow.ThreadSettingsLeaveGroupRow;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.Me6, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47197Me6 {
    public static ThreadSettingsLeaveGroupRow A00(Context context, ThreadSummary threadSummary, C31759Es8 c31759Es8) {
        C18P.A1J(context, c31759Es8);
        ThreadSettingsLeaveGroupRow threadSettingsLeaveGroupRow = new ThreadSettingsLeaveGroupRow();
        threadSettingsLeaveGroupRow.A00 = context;
        threadSettingsLeaveGroupRow.A01 = threadSummary;
        threadSettingsLeaveGroupRow.A02 = c31759Es8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsLeaveGroupRow;
    }
}
