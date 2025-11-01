package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class Fg1 {
    public Context A00;

    @NeverInline
    public final void A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        Context context = this.A00;
        C273418w.A0J(AbstractC165607oQ.A0J(), ED8.A00(this, fbUserSession, 29), ((C32885Fdz) C273418w.A0D(C273318u.A01(context, 98789))).A00(context, fbUserSession, threadKey));
    }

    @NeverInline
    public final void A01(FbUserSession fbUserSession, String str, String str2) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC22358AkJ.A0f().A0C(this.A00, AbstractC93734aB.A0G(str), Uri.parse(str2), fbUserSession, C0RG.A04);
    }
}
