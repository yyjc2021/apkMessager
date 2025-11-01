package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.groupphoto.threadsettingsmenuitem.ChangeGroupImageMenuItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fk3, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33107Fk3 {
    public static ChangeGroupImageMenuItem A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, Capabilities capabilities) {
        AbstractC93764aE.A0k(1, context, fbUserSession, capabilities);
        C24750yX.A0G(c0x0, 5);
        ChangeGroupImageMenuItem changeGroupImageMenuItem = new ChangeGroupImageMenuItem();
        changeGroupImageMenuItem.A00 = context;
        changeGroupImageMenuItem.A02 = fbUserSession;
        changeGroupImageMenuItem.A04 = capabilities;
        changeGroupImageMenuItem.A01 = c0x0;
        if (threadSummary == null) {
            throw AnonymousClass001.A0O();
        }
        changeGroupImageMenuItem.A03 = threadSummary;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return changeGroupImageMenuItem;
    }
}
