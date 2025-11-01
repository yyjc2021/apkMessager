package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;

/* renamed from: X.8ZZ, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8ZZ {
    public static final boolean A00(Message message) {
        MessageRepliedTo messageRepliedTo = message.A0G;
        return (messageRepliedTo != null ? messageRepliedTo.A05 : null) == EnumC182988jL.A02;
    }
}
