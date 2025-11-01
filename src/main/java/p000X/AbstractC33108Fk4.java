package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsmenuitem.LeaveConversationMenuItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fk4, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33108Fk4 {
    public static LeaveConversationMenuItem A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, HPU hpu, InterfaceC30127E9n interfaceC30127E9n) {
        C24750yX.A0G(context, 1);
        AbstractC22363AkO.A0u(3, c0x0, interfaceC30127E9n, hpu, fbUserSession);
        LeaveConversationMenuItem leaveConversationMenuItem = new LeaveConversationMenuItem();
        leaveConversationMenuItem.A00 = context;
        leaveConversationMenuItem.A01 = c0x0;
        leaveConversationMenuItem.A08 = interfaceC30127E9n;
        leaveConversationMenuItem.A07 = hpu;
        leaveConversationMenuItem.A02 = fbUserSession;
        if (threadSummary == null) {
            throw AnonymousClass001.A0O();
        }
        leaveConversationMenuItem.A06 = threadSummary;
        leaveConversationMenuItem.A05 = C273518x.A00(83061);
        leaveConversationMenuItem.A03 = C273318u.A01(context, 100568);
        leaveConversationMenuItem.A04 = C273318u.A01(context, 16689);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return leaveConversationMenuItem;
    }
}
