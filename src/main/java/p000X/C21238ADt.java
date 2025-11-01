package p000X;

import com.facebook.messaging.model.messages.MessageRepliedTo;

/* renamed from: X.ADt, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21238ADt implements InterfaceC21981Ade {
    public static final C21238ADt A00 = new C21238ADt();

    @Override // p000X.InterfaceC21981Ade
    public final String BFm(C181488gO c181488gO) {
        MessageRepliedTo messageRepliedTo = c181488gO.A03.A0G;
        if (messageRepliedTo != null) {
            return messageRepliedTo.A0D;
        }
        return null;
    }
}
