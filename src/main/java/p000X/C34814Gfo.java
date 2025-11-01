package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.Gfo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34814Gfo implements InterfaceC44221Kt3 {
    public final /* synthetic */ C138126dU A00;

    public C34814Gfo(C138126dU c138126dU) {
        this.A00 = c138126dU;
    }

    @Override // p000X.InterfaceC44221Kt3
    public void Buc() {
        Message message;
        C138126dU c138126dU = this.A00;
        CallerContext callerContext = C138126dU.A1h;
        C138266di c138266di = c138126dU.A0t;
        if (c138266di != null && (message = c138126dU.A0Z) != null) {
            c138266di.A00 = message.A1f;
        }
        c138126dU.A1K.onClick(c138126dU.A0y);
    }
}
