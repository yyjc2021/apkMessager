package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.8YH */
/* loaded from: classes5.dex */
public final class C8YH {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final boolean A03;

    public C8YH(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 16775);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 16774);
        C273418w c273418wA00 = C273518x.A00(16776);
        this.A02 = c273418wA00;
        this.A03 = C2NL.A00((C2NL) c273418wA00.A00.get());
    }

    public static final String A00(ParticipantInfo participantInfo, ThreadSummary threadSummary, C8YH c8yh) {
        if (participantInfo == null) {
            return null;
        }
        String strA0E = ((C2NJ) c8yh.A01.A00.get()).A0E(threadSummary, participantInfo.A0G.f3830id);
        return strA0E == null ? ((C2NK) c8yh.A00.A00.get()).A02(participantInfo, c8yh.A03) : strA0E;
    }
}
