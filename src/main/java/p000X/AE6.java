package p000X;

import com.facebook.messaging.model.messages.MessageRepliedTo;
import java.util.List;

/* loaded from: classes5.dex */
public final class AE6 implements InterfaceC21997Adu {
    public final /* synthetic */ C8Z1 A00;

    public AE6(C8Z1 c8z1) {
        this.A00 = c8z1;
    }

    @Override // p000X.InterfaceC21997Adu
    public List AsK(C181488gO c181488gO) {
        C8Z1 c8z1 = this.A00;
        MessageRepliedTo messageRepliedTo = c181488gO.A03.A0G;
        if (messageRepliedTo != null) {
            return c8z1.A00(messageRepliedTo);
        }
        throw AnonymousClass001.A0O();
    }
}
