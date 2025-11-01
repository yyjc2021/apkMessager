package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;

/* renamed from: X.AvE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23002AvE {
    public final E76 A00;

    public C23002AvE(Context context, FbUserSession fbUserSession, C26960CmO c26960CmO, DrawerFolderKey drawerFolderKey, MigColorScheme migColorScheme, String str) {
        E76 c28000DHx;
        if (str.equals("CMAudioChannel")) {
            c28000DHx = new C28000DHx(context, fbUserSession, c26960CmO, drawerFolderKey, migColorScheme);
        } else {
            if (!str.equals(ServerW3CShippingAddressConstants.DEFAULT)) {
                throw C18P.A0h(str);
            }
            c28000DHx = new C23004AvG(context, fbUserSession, c26960CmO, drawerFolderKey, migColorScheme);
        }
        this.A00 = c28000DHx;
    }
}
