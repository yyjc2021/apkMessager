package p000X;

import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.ATc, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21604ATc implements Runnable {
    public static final String __redex_internal_original_name = "QuickReplyController$quickReplyListener$1$onItemClick$callbackRunnable$1";
    public final /* synthetic */ C181748gx A00;
    public final /* synthetic */ QuickReplyItem A01;
    public final /* synthetic */ ThreadKey A02;

    public RunnableC21604ATc(C181748gx c181748gx, QuickReplyItem quickReplyItem, ThreadKey threadKey) {
        this.A00 = c181748gx;
        this.A01 = quickReplyItem;
        this.A02 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C137436cH c137436cH = this.A00.A0A;
        if (c137436cH != null) {
            c137436cH.A00(this.A01, this.A02);
        }
    }
}
