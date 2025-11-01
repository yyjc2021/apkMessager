package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.7XL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7XL {
    public final C7St A00;

    public C7XL(FbUserSession fbUserSession, DrawerFolderKey drawerFolderKey, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C7St c7St = new C7St();
        c7St.A01 = C1Y9.A02;
        c7St.A08 = C1YE.A01;
        c7St.A00 = fbUserSession;
        c7St.A05 = drawerFolderKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c7St;
    }
}
