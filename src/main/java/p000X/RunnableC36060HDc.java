package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.HDc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36060HDc implements Runnable {
    public static final String __redex_internal_original_name = "ChatHeadsIntentDispatcher$sendChatHeadsIntentOnAppUIInitialized$1";
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C5Vq A02;

    public RunnableC36060HDc(Intent intent, FbUserSession fbUserSession, C5Vq c5Vq) {
        this.A02 = c5Vq;
        this.A01 = fbUserSession;
        this.A00 = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5Vq c5Vq = this.A02;
        C5Vq.A02(this.A00, c5Vq);
        c5Vq.A00 = true;
    }
}
