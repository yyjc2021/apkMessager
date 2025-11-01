package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removemoderatormenuitem.RemoveModeratorMenuItemImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cbx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26345Cbx {
    public static RemoveModeratorMenuItemImplementation A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, C26140CTq c26140CTq, EBN ebn, MigColorScheme migColorScheme, User user) {
        C24750yX.A0G(context, 1);
        AbstractC22363AkO.A1V(c41681s6, migColorScheme, ebn, user, c26140CTq);
        AbstractC22360AkL.A1Q(c0x0, fbUserSession);
        RemoveModeratorMenuItemImplementation removeModeratorMenuItemImplementation = new RemoveModeratorMenuItemImplementation();
        removeModeratorMenuItemImplementation.A00 = context;
        removeModeratorMenuItemImplementation.A04 = c41681s6;
        removeModeratorMenuItemImplementation.A07 = migColorScheme;
        removeModeratorMenuItemImplementation.A06 = ebn;
        removeModeratorMenuItemImplementation.A08 = user;
        removeModeratorMenuItemImplementation.A05 = c26140CTq;
        removeModeratorMenuItemImplementation.A01 = c0x0;
        removeModeratorMenuItemImplementation.A02 = fbUserSession;
        removeModeratorMenuItemImplementation.A03 = AbstractC22354AkF.A0S();
        removeModeratorMenuItemImplementation.A0A = new C23370uy();
        removeModeratorMenuItemImplementation.A0B = new C23370uy();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return removeModeratorMenuItemImplementation;
    }
}
