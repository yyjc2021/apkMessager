package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class G6E {
    @NeverInline
    public void A00(FbUserSession fbUserSession, String str) {
        C18O.A1K(fbUserSession, 0, str);
        C24K c24k = (C24K) C272118f.A01(65681);
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.chatheads.ACTION_CLOSE_CHAT_HEADS_FOR_BLOCKING");
        intentA08.putExtra("com.facebook.orca.chatheads.EXTRA_BLOCKING_URL", str);
        intentA08.putExtra("com.facebook.orca.chatheads.EXTRA_BLOCKING_IN_FOREGROUND", false);
        C24K.A00(intentA08, c24k);
    }
}
