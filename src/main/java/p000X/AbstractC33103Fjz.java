package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.showgroupmembers.ThreadSettingsSeeGroupMembersGroupRow;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fjz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33103Fjz {
    public static ThreadSettingsSeeGroupMembersGroupRow A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C18P.A1I(fbUserSession, context);
        ThreadSettingsSeeGroupMembersGroupRow threadSettingsSeeGroupMembersGroupRow = new ThreadSettingsSeeGroupMembersGroupRow();
        threadSettingsSeeGroupMembersGroupRow.A01 = fbUserSession;
        threadSettingsSeeGroupMembersGroupRow.A00 = context;
        threadSettingsSeeGroupMembersGroupRow.A03 = threadSummary;
        threadSettingsSeeGroupMembersGroupRow.A02 = C273318u.A00(82505);
        threadSettingsSeeGroupMembersGroupRow.A04 = (C41321rL) C272118f.A01(66086);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsSeeGroupMembersGroupRow;
    }
}
