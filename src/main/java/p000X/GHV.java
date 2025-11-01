package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.google.common.base.Objects;

/* loaded from: classes7.dex */
public abstract class GHV {
    public static final C101534oV A00;
    public static final C101534oV A01;
    public static final C101534oV A02;
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public static final C28051Cd A05;

    static {
        C28051Cd c28051CdA0K = C18O.A0K(AbstractC28041Cc.A04, "znotif/");
        A05 = c28051CdA0K;
        A03 = C18O.A0K(c28051CdA0K, "last_web_sent_ms");
        A04 = C18O.A0K(c28051CdA0K, "oldest_zp_wakeup");
        C101534oV c101534oV = new C101534oV("/znotif/");
        A02 = c101534oV;
        C4JC c4jcA06 = c101534oV.A06("msg_time/");
        C24750yX.A0C(c4jcA06);
        C101534oV c101534oV2 = (C101534oV) c4jcA06;
        A00 = c101534oV2;
        C4JC c4jcA062 = c101534oV2.A06("def");
        C24750yX.A0C(c4jcA062);
        A01 = (C101534oV) c4jcA062;
    }

    public static final boolean A00(Message message, String str) {
        C24750yX.A0G(str, 1);
        ParticipantInfo participantInfo = message.A0L;
        return Objects.equal(participantInfo != null ? participantInfo.A0G.f3830id : null, str);
    }
}
