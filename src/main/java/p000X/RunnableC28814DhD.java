package p000X;

import com.facebook.messaging.model.messages.Message;

/* renamed from: X.DhD */
/* loaded from: classes6.dex */
public final class RunnableC28814DhD implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerReplySender$sendMessage$1";
    public final /* synthetic */ Message A00;
    public final /* synthetic */ C28369DWo A01;
    public final /* synthetic */ String A02;

    public RunnableC28814DhD(Message message, C28369DWo c28369DWo, String str) {
        this.A01 = c28369DWo;
        this.A00 = message;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A02.CTR(this.A00, this.A02);
    }
}
