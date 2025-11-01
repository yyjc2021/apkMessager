package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.contactinfomenu.viewprofilecontactmenuitem.ViewProfileContactMenuItemImplementation;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fjo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33092Fjo {
    public static ViewProfileContactMenuItemImplementation A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, GBI gbi, User user) {
        C18Q.A0W(context, user, c0x0);
        C24750yX.A0G(fbUserSession, 5);
        ViewProfileContactMenuItemImplementation viewProfileContactMenuItemImplementation = new ViewProfileContactMenuItemImplementation();
        viewProfileContactMenuItemImplementation.A00 = context;
        viewProfileContactMenuItemImplementation.A05 = user;
        viewProfileContactMenuItemImplementation.A01 = c0x0;
        viewProfileContactMenuItemImplementation.A04 = gbi;
        viewProfileContactMenuItemImplementation.A02 = fbUserSession;
        viewProfileContactMenuItemImplementation.A03 = C273318u.A01(context, 65790);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return viewProfileContactMenuItemImplementation;
    }
}
