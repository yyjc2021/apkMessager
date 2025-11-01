package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.ARl, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21561ARl implements Runnable {
    public static final String __redex_internal_original_name = "QuickReplyController$hideQuickReply$internalEndAction$1";
    public final /* synthetic */ C181748gx A00;
    public final /* synthetic */ Runnable A01;

    public RunnableC21561ARl(C181748gx c181748gx, Runnable runnable) {
        this.A00 = c181748gx;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C181748gx c181748gx = this.A00;
        C95L c95l = (C95L) C273418w.A0D(c181748gx.A0Q);
        boolean z = c181748gx.A0L;
        FbUserSession fbUserSession = c181748gx.A07;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        c95l.A00 = fbUserSession;
        c95l.A02 = null;
        c95l.A04 = z;
        c95l.A07();
        Runnable runnable = this.A01;
        if (runnable != null) {
            runnable.run();
        }
    }
}
