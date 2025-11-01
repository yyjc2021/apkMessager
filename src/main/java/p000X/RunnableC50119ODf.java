package p000X;

import com.facebook.messaging.model.messages.Message;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ODf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50119ODf implements Runnable {
    public static final String __redex_internal_original_name = "MessageEffectAnimationHandler$onMessageListChangedInner$2";
    public final /* synthetic */ Message A00;
    public final /* synthetic */ C134766Ty A01;
    public final /* synthetic */ C181488gO A02;

    @NeverInline
    public RunnableC50119ODf(Message message, C134766Ty c134766Ty, C181488gO c181488gO) {
        this.A01 = c134766Ty;
        this.A00 = message;
        this.A02 = c181488gO;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C134766Ty c134766Ty = this.A01;
        Message message = this.A00;
        C24750yX.A0F(message);
        C181488gO c181488gO = this.A02;
        if (c181488gO == null) {
            throw AnonymousClass001.A0O();
        }
        Message message2 = c181488gO.A03;
        C24750yX.A0B(message2);
        synchronized (c134766Ty) {
            if (c134766Ty.A0H.isVisible()) {
                C60942pY c60942pYA0N = AbstractC44811L6q.A0N(new C2pS((C60842pM) C273418w.A0D(c134766Ty.A05), EnumC60882pR.A04), "effects");
                c60942pYA0N.A05(C49836O0o.A00);
                c60942pYA0N.A06(new C3U4(2, c134766Ty, message, message2), C273418w.A0E(c134766Ty.A0D));
            }
        }
    }
}
