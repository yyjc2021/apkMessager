package p000X;

import com.facebook.messaging.model.messages.Message;

/* renamed from: X.HCy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36056HCy implements Runnable {
    public static final String __redex_internal_original_name = "SendMessageManager$10";
    public final /* synthetic */ Message A00;
    public final /* synthetic */ C5QQ A01;

    public RunnableC36056HCy(Message message, C5QQ c5qq) {
        this.A01 = c5qq;
        this.A00 = message;
    }

    @Override // java.lang.Runnable
    public void run() {
        C5QQ.A0B(this.A00, this.A01);
    }
}
