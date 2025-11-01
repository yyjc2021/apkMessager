package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.8aw */
/* loaded from: classes5.dex */
public final class C178858aw {
    public final C273418w A02 = C273518x.A00(131141);
    public final C273418w A00 = C273518x.A00(67605);
    public final C273418w A01 = C273318u.A00(67942);

    public static final boolean A00(C178858aw c178858aw, Message message) {
        ParticipantInfo participantInfo;
        if (c178858aw.A02.A00.get() == C02P.A0Q && !message.A2D && ((!C2A7.A0D(message) || (participantInfo = message.A0L) == null || participantInfo.A08 != C1CR.A05 || C18N.A1X(C273418w.A09(c178858aw.A01), 36312874746386455L)) && message.A04() == C2A9.A0N && ((message.A1V == null || !C2A7.A0a(message)) && !C2A7.A0s(message) && !C2A7.A0v(message) && !C2A7.A0L(message) && !C2A7.A0l(message)))) {
            C4IH c4ih = (C4IH) c178858aw.A00.A00.get();
            Integer numA0S = ThreadKey.A0S(message.A0V);
            C24750yX.A0C(numA0S);
            if (!c4ih.A03(numA0S)) {
                return !C8ZZ.A00(message);
            }
        }
        return false;
    }
}
