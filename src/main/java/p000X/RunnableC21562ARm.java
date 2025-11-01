package p000X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.ARm, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21562ARm implements Runnable {
    public static final String __redex_internal_original_name = "QuickReplyController$quickReplyListener$1$onConversationStarterClicked$1";
    public final /* synthetic */ C181748gx A00;
    public final /* synthetic */ Runnable A01;

    public RunnableC21562ARm(C181748gx c181748gx, Runnable runnable) {
        this.A00 = c181748gx;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C181748gx c181748gx = this.A00;
        AbstractC93754aD.A0z(c181748gx.A0U).schedule(this.A01, 400L, TimeUnit.MILLISECONDS);
    }
}
