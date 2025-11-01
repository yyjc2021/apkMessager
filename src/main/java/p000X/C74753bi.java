package p000X;

import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.TimerTask;

/* renamed from: X.3bi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74753bi extends TimerTask {
    public static final String __redex_internal_original_name = "PairedThreadUncommittedDrafts$removeDraftDelayed$$inlined$schedule$1";
    public final /* synthetic */ C2PY A00;
    public final /* synthetic */ MessageDraft A01;
    public final /* synthetic */ ThreadKey A02;

    public C74753bi(C2PY c2py, MessageDraft messageDraft, ThreadKey threadKey) {
        this.A00 = c2py;
        this.A02 = threadKey;
        this.A01 = messageDraft;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        C2PY c2py = this.A00;
        ThreadKey threadKey = this.A02;
        MessageDraft messageDraft = C2PY.A02;
        c2py.A00.remove(C2PZ.A00(threadKey), this.A01);
    }
}
