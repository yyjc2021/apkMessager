package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.D0m */
/* loaded from: classes6.dex */
public final class C27702D0m {
    public static C27959DGh A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, String str, boolean z) {
        C18O.A1N(fbUserSession, 2, c70z);
        C27959DGh c27959DGh = new C27959DGh();
        c27959DGh.A00 = context;
        c27959DGh.A01 = fbUserSession;
        c27959DGh.A04 = str;
        c27959DGh.A05 = z;
        c27959DGh.A03 = c70z;
        c27959DGh.A02 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27959DGh;
    }
}
