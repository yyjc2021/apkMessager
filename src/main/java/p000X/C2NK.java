package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.2NK */
/* loaded from: classes2.dex */
public final class C2NK {
    public final C48332Ba A00;
    public final C2NL A01 = (C2NL) C272118f.A01(16776);

    public C2NK(FbUserSession fbUserSession) {
        this.A00 = (C48332Ba) C1C7.A04(fbUserSession, 65744);
    }

    public String A00(ParticipantInfo participantInfo) {
        User userA00;
        UserKey userKey = participantInfo.A0G;
        String strA00 = (userKey == null || (userA00 = this.A00.A00(userKey)) == null) ? participantInfo.A0A.A00 : userA00.A0a.A00();
        return strA00 == null ? participantInfo.A09.A00 : strA00;
    }

    public String A01(ParticipantInfo participantInfo) {
        UserKey userKey = participantInfo.A0G;
        String strA01 = this.A01.A01(userKey != null ? this.A00.A00(userKey) : null);
        return AbstractC29281Ij.A0A(strA01) ? participantInfo.A0A.A00 : strA01;
    }

    public String A02(ParticipantInfo participantInfo, boolean z) {
        UserKey userKey = participantInfo.A0G;
        String strA02 = this.A01.A02(userKey != null ? this.A00.A00(userKey) : null, z);
        return AbstractC29281Ij.A0A(strA02) ? participantInfo.A0A.A00 : strA02;
    }
}
