package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.sharecontact.entrypoints.threadsettingsrow.ThreadSettingsShareContactRow;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.Me4, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47195Me4 {
    public static ThreadSettingsShareContactRow A00(Context context, FbUserSession fbUserSession, User user) {
        C18P.A1J(context, fbUserSession);
        ThreadSettingsShareContactRow threadSettingsShareContactRow = new ThreadSettingsShareContactRow();
        threadSettingsShareContactRow.A00 = context;
        threadSettingsShareContactRow.A01 = fbUserSession;
        threadSettingsShareContactRow.A02 = C273318u.A00(98359);
        if (user == null) {
            throw C18N.A0j();
        }
        threadSettingsShareContactRow.A03 = user;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsShareContactRow;
    }
}
