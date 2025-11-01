package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class D01 {
    public static final void A00(Context context, FbUserSession fbUserSession, String str) {
        C24750yX.A0I(fbUserSession, context);
        AbstractC22358AkJ.A0f().A0C(context, AbstractC93734aB.A0G(AbstractC22356AkH.A0A(new Uri.Builder().scheme("fb").authority("groupAdminAssistant"), "group_id", str).toString()), null, fbUserSession, C0RG.A00);
    }
}
