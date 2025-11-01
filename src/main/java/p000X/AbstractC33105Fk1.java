package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.showmemberrequests.ThreadSettingsShowMemberRequestsRow;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fk1, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33105Fk1 {
    public static ThreadSettingsShowMemberRequestsRow A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, InterfaceC30127E9n interfaceC30127E9n, C33901cz c33901cz) {
        long j = ThreadSettingsShowMemberRequestsRow.A08;
        AbstractC165637oT.A1P(context, fbUserSession, interfaceC30127E9n);
        C24750yX.A0G(c33901cz, 5);
        ThreadSettingsShowMemberRequestsRow threadSettingsShowMemberRequestsRow = new ThreadSettingsShowMemberRequestsRow();
        threadSettingsShowMemberRequestsRow.A00 = context;
        threadSettingsShowMemberRequestsRow.A01 = fbUserSession;
        threadSettingsShowMemberRequestsRow.A05 = threadSummary;
        threadSettingsShowMemberRequestsRow.A06 = interfaceC30127E9n;
        threadSettingsShowMemberRequestsRow.A07 = c33901cz;
        threadSettingsShowMemberRequestsRow.A02 = ECG.A0N();
        threadSettingsShowMemberRequestsRow.A03 = C273518x.A00(83061);
        threadSettingsShowMemberRequestsRow.A04 = AbstractC29061Hl.A02(fbUserSession, 83062);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsShowMemberRequestsRow;
    }
}
