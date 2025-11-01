package messenger_psi_odin_model_checker_android;

import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C18P;
import p000X.N25;
import p000X.Nt7;

/* loaded from: classes9.dex */
public final class MessengerPsiOdinModelCheckerAndroidBridge {
    public static final MessengerPsiOdinModelCheckerAndroidBridge INSTANCE = new MessengerPsiOdinModelCheckerAndroidBridge();

    public static final boolean isMessengerPsiOdinModelDownloaded() {
        FbUserSession fbUserSessionA0K = C18P.A0K();
        return ((N25) AbstractC29061Hl.A06(fbUserSessionA0K, 132713)).A02(new Nt7(fbUserSessionA0K)).length() > 0;
    }
}
