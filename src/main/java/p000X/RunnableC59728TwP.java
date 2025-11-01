package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.TwP, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59728TwP implements Runnable {
    public static final String __redex_internal_original_name = "ThreadCutoverViewOpenHelper$openE2EEChatHeadAndRemoveOpenChatHead$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C34234GDz A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ String A04;

    public RunnableC59728TwP(FbUserSession fbUserSession, C34234GDz c34234GDz, ThreadKey threadKey, ThreadKey threadKey2, String str) {
        this.A01 = c34234GDz;
        this.A00 = fbUserSession;
        this.A02 = threadKey;
        this.A04 = str;
        this.A03 = threadKey2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5Vq c5Vq = this.A01.A07;
        FbUserSession fbUserSession = this.A00;
        ThreadKey threadKey = this.A02;
        String str = this.A04;
        c5Vq.A03(fbUserSession, threadKey, null, null, str, true, false);
        c5Vq.A04(fbUserSession, this.A03, str);
    }
}
