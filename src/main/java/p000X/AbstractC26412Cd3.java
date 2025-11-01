package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.contactinfomenu.hidecontactmenuitem.HideContactMenuItemImplementation;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cd3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26412Cd3 {
    public static HideContactMenuItemImplementation A00(Context context, C0X0 c0x0, C2w4 c2w4, FbUserSession fbUserSession, C48U c48u, MontageBucketPreview montageBucketPreview, GBI gbi, Note note, User user, String str, int i) {
        AbstractC22363AkO.A1U(context, user, str, c0x0);
        C24750yX.A0G(fbUserSession, 7);
        HideContactMenuItemImplementation hideContactMenuItemImplementation = new HideContactMenuItemImplementation();
        hideContactMenuItemImplementation.A01 = context;
        hideContactMenuItemImplementation.A0A = user;
        hideContactMenuItemImplementation.A0B = str;
        hideContactMenuItemImplementation.A02 = c0x0;
        hideContactMenuItemImplementation.A00 = i;
        hideContactMenuItemImplementation.A03 = c2w4;
        hideContactMenuItemImplementation.A04 = fbUserSession;
        hideContactMenuItemImplementation.A08 = gbi;
        hideContactMenuItemImplementation.A09 = note;
        hideContactMenuItemImplementation.A07 = montageBucketPreview;
        hideContactMenuItemImplementation.A06 = c48u;
        hideContactMenuItemImplementation.A05 = C273318u.A00(147806);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return hideContactMenuItemImplementation;
    }
}
