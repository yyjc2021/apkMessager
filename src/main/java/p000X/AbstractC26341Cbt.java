package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removeadminmenuitem.RemoveAdminMenuItemImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cbt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26341Cbt {
    public static RemoveAdminMenuItemImplementation A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, C26140CTq c26140CTq, EBN ebn, MigColorScheme migColorScheme, User user) {
        C24750yX.A0G(context, 1);
        AbstractC22363AkO.A1V(c41681s6, migColorScheme, ebn, user, c26140CTq);
        AbstractC22360AkL.A1Q(c0x0, fbUserSession);
        RemoveAdminMenuItemImplementation removeAdminMenuItemImplementation = new RemoveAdminMenuItemImplementation();
        removeAdminMenuItemImplementation.A00 = context;
        removeAdminMenuItemImplementation.A04 = c41681s6;
        removeAdminMenuItemImplementation.A07 = migColorScheme;
        removeAdminMenuItemImplementation.A06 = ebn;
        removeAdminMenuItemImplementation.A08 = user;
        removeAdminMenuItemImplementation.A05 = c26140CTq;
        removeAdminMenuItemImplementation.A01 = c0x0;
        removeAdminMenuItemImplementation.A02 = fbUserSession;
        removeAdminMenuItemImplementation.A03 = AbstractC22354AkF.A0S();
        removeAdminMenuItemImplementation.A0A = new C23370uy();
        removeAdminMenuItemImplementation.A0B = new C23370uy();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return removeAdminMenuItemImplementation;
    }
}
