package p000X;

import com.facebook.messaging.model.messages.Message;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FQP extends Exception {
    public Message failedMessage;

    public FQP(Message message, String str) {
        super(str);
        Preconditions.checkArgument(C18O.A1W(message.A04(), C2A9.A0A));
        this.failedMessage = message;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
