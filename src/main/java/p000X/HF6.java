package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class HF6 implements Runnable {
    public static final String __redex_internal_original_name = "ThreadCutoverViewOpenHelper$openThreadViewForUserInChatHeadsUseNavigationApi$1$onSuccess$1";
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C34234GDz A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ String A05;

    public HF6(Bundle bundle, FbUserSession fbUserSession, C34234GDz c34234GDz, ThreadKey threadKey, ThreadKey threadKey2, String str) {
        this.A02 = c34234GDz;
        this.A01 = fbUserSession;
        this.A03 = threadKey;
        this.A05 = str;
        this.A00 = bundle;
        this.A04 = threadKey2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5Vq c5Vq = this.A02.A07;
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKey = this.A03;
        String str = this.A05;
        Bundle bundle = this.A00;
        Intent intentA00 = C5Vq.A00(c5Vq, "com.facebook.orca.chatheads.ACTION_POPUP_CHAT_HEAD");
        if (bundle != null) {
            intentA00.putExtras(bundle);
        }
        intentA00.putExtra(AbstractC93724aA.A00(73), threadKey);
        intentA00.putExtra(AnonymousClass000.A00(9), str);
        C5Vq.A01(intentA00, fbUserSession, c5Vq);
        ThreadKey threadKey2 = this.A04;
        if (threadKey2 != null) {
            c5Vq.A04(fbUserSession, threadKey2, str);
        }
    }
}
