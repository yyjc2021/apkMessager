package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes5.dex */
public final class AV5 implements Runnable {
    public static final String __redex_internal_original_name = "ComposerPlatformQuickReply$onKeyboardClosed$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C137416cF A01;
    public final /* synthetic */ InterfaceC187048r6 A02;
    public final /* synthetic */ ThreadSummary A03;
    public final /* synthetic */ boolean A04;

    public AV5(FbUserSession fbUserSession, C137416cF c137416cF, InterfaceC187048r6 interfaceC187048r6, ThreadSummary threadSummary, boolean z) {
        this.A01 = c137416cF;
        this.A00 = fbUserSession;
        this.A02 = interfaceC187048r6;
        this.A04 = z;
        this.A03 = threadSummary;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A04(this.A00, this.A02, this.A03, this.A04);
    }
}
