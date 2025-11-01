package p000X;

import com.facebook.messaging.model.messages.Message;

/* renamed from: X.Dgx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28798Dgx implements Runnable {
    public static final String __redex_internal_original_name = "OrcaMessageSender$sendMessage$1";
    public final /* synthetic */ C28368DWn A00;
    public final /* synthetic */ Message A01;
    public final /* synthetic */ String A02;

    public RunnableC28798Dgx(C28368DWn c28368DWn, Message message, String str) {
        this.A00 = c28368DWn;
        this.A01 = message;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EBB ebb = this.A00.A01;
        Message message = this.A01;
        ((C136726b0) ebb).A00.A1n(AbstractC27681Czq.A00(this.A02), message);
    }
}
