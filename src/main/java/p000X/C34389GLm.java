package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.GLm */
/* loaded from: classes7.dex */
public final class C34389GLm {
    public static final void A00(Context context, FbUserSession fbUserSession, String str) {
        C24750yX.A0I(fbUserSession, context);
        C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
        String str2 = ((FbUserSessionImpl) fbUserSession).A00;
        N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.mca.biim.saved_replies.templates");
        n3iA0D.A02("page_id", str2);
        n3iA0D.A02("entry_point", str);
        AbstractC165607oQ.A1F(context, c44827L7jA06, n3iA0D);
    }

    public static final void A01(Context context, FbUserSession fbUserSession, String str, String str2, String str3) {
        C24750yX.A0G(context, 1);
        C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
        String str4 = ((FbUserSessionImpl) fbUserSession).A00;
        N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.mca.biim.saved_replies.null_state");
        n3iA0D.A02("page_id", str4);
        if (str != null) {
            n3iA0D.A02("saved_reply_id", str);
        }
        if (str2 != null) {
            n3iA0D.A02("initial_message", str2);
        }
        if (str3 != null) {
            n3iA0D.A02("entry_point", str3);
        }
        AbstractC165607oQ.A1F(context, c44827L7jA06, n3iA0D);
    }
}
