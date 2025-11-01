package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;

/* renamed from: X.2Pp */
/* loaded from: classes2.dex */
public final class C51472Pp {
    public final UserKey A00 = (UserKey) C273318u.A00(66272).A00.get();

    public static final boolean A00(ThreadSummary threadSummary, C51472Pp c51472Pp) {
        if (threadSummary.A0c != EnumC28011By.A0M) {
            return false;
        }
        EnumC50882Mq enumC50882MqB0f = threadSummary.B0f();
        if (enumC50882MqB0f != EnumC50882Mq.A07 && enumC50882MqB0f != EnumC50882Mq.A06 && enumC50882MqB0f != EnumC50882Mq.A05 && enumC50882MqB0f != EnumC50882Mq.A04) {
            return false;
        }
        ParticipantInfo participantInfo = threadSummary.A0e;
        return participantInfo == null || !Objects.equal(c51472Pp.A00, participantInfo.A0G);
    }
}
