package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Optional;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashSet;
import java.util.Map;

/* renamed from: X.3RR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3RR implements InterfaceC36402HRc {
    public final InterfaceC36402HRc A00;
    public final Map A01;

    public C3RR(InterfaceC36402HRc interfaceC36402HRc, ImmutableList immutableList) {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        HashSet hashSet = new HashSet(immutableList.size());
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            ParticipantInfo participantInfo = (ParticipantInfo) c4ggA0e.next();
            UserKey userKey = participantInfo.A0G;
            C24750yX.A0B(userKey);
            if (hashSet.add(userKey)) {
                builder.put(userKey, participantInfo);
            }
        }
        this.A01 = builder.build();
        this.A00 = interfaceC36402HRc;
    }

    @Override // p000X.InterfaceC36402HRc
    public Optional BQX(UserKey userKey) {
        C24750yX.A0G(userKey, 0);
        ParticipantInfo participantInfo = (ParticipantInfo) this.A01.get(userKey);
        if (participantInfo == null) {
            return this.A00.BQX(userKey);
        }
        C1CP c1cp = new C1CP();
        UserKey userKey2 = participantInfo.A0G;
        c1cp.A01(userKey2.type, userKey2.f3830id);
        String str = participantInfo.A0A.A00;
        c1cp.A0v = str;
        c1cp.A1O = participantInfo.A0D.A00;
        c1cp.A0M = participantInfo.A07;
        int i = participantInfo.A01;
        int i2 = participantInfo.A00;
        c1cp.A05 = i;
        c1cp.A04 = i2;
        C1CR c1cr = participantInfo.A08;
        c1cp.A00(c1cr);
        c1cp.A1b = participantInfo.A0N;
        c1cp.A0f = participantInfo.A0H;
        c1cp.A0j = participantInfo.A0J;
        c1cp.A2J = participantInfo.A0P;
        SecretString secretString = participantInfo.A0E;
        c1cp.A1P = secretString != null ? secretString.A00 : null;
        c1cp.A18 = "ParticipantInfoUserStrategy";
        if (c1cr == C1CR.A05) {
            c1cp.A1O = str;
        }
        return new Present(new User(c1cp));
    }
}
