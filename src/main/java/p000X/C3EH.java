package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.groupinvite.plugins.clickhandler.groupinviteclickhandler.GroupInviteClickHandler;
import redex.C$StoreFenceHelper;

/* renamed from: X.3EH, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3EH {
    public static GroupInviteClickHandler A00(FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C29B c29b) {
        C18P.A1J(fbUserSession, interfaceC875145m);
        GroupInviteClickHandler groupInviteClickHandler = new GroupInviteClickHandler();
        groupInviteClickHandler.A00 = fbUserSession;
        groupInviteClickHandler.A02 = c29b;
        groupInviteClickHandler.A01 = interfaceC875145m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return groupInviteClickHandler;
    }
}
