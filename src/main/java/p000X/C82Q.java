package p000X;

import com.facebook.messaging.model.messages.Message;
import com.google.common.collect.ImmutableList;

/* renamed from: X.82Q */
/* loaded from: classes5.dex */
public final class C82Q {
    public final InterfaceC17960lN A00 = (InterfaceC17960lN) C272118f.A01(131160);

    public static boolean A00(Message message) {
        ImmutableList immutableList = C2A7.A06;
        Long l = message.A1V;
        return l == null || !C2A7.A0a(message) || C2A7.A0n(message) || message.A04() == C2A9.A0A || l.longValue() == 1;
    }

    public boolean A01(Message message) {
        ImmutableList immutableList = C2A7.A06;
        Long l = message.A1V;
        return (l == null || A00(message) || A00(message) || (message.A05 + l.longValue()) - this.A00.now() > 0) ? false : true;
    }
}
