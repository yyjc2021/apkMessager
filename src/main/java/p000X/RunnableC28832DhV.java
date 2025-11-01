package p000X;

import com.facebook.messaging.model.messages.Message;

/* renamed from: X.DhV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28832DhV implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewMessagesFragment$44";
    public final /* synthetic */ Message A00;
    public final /* synthetic */ CUD A01;
    public final /* synthetic */ C6SR A02;

    public RunnableC28832DhV(Message message, CUD cud, C6SR c6sr) {
        this.A02 = c6sr;
        this.A00 = message;
        this.A01 = cud;
    }

    @Override // java.lang.Runnable
    public void run() throws NumberFormatException {
        C6SR.A0L(this.A00, this.A01, this.A02);
    }
}
