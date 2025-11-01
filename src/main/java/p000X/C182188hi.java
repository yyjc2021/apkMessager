package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.commmunitymessaging.role.participantmetadata.CommunityRoleParticipantMetadata;

/* renamed from: X.8hi */
/* loaded from: classes5.dex */
public final class C182188hi {
    public final C273418w A01 = C273318u.A00(66265);
    public final C273418w A00 = C273318u.A00(67838);

    public static final boolean A00(ThreadParticipant threadParticipant) {
        C2MG c2mgA00;
        if (threadParticipant != null) {
            return threadParticipant.A0F || (c2mgA00 = threadParticipant.A00()) == C2MG.A05 || c2mgA00 == C2MG.A02;
        }
        return false;
    }

    public final ThreadParticipant A01(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        if (threadSummary == null) {
            return null;
        }
        C0M4 c0m4 = this.A01.A00;
        if (c0m4.get() == null || c0m4.get() == null) {
            return null;
        }
        AbstractC29061Hl.A06(fbUserSession, 16774);
        User user = (User) c0m4.get();
        if (user != null) {
            return C2NJ.A04(threadSummary, user.A0n);
        }
        throw AnonymousClass001.A0O();
    }

    public final boolean A02(ThreadParticipant threadParticipant) {
        C273418w.A0G(this.A00);
        if (threadParticipant == null) {
            return false;
        }
        CommunityRoleParticipantMetadata communityRoleParticipantMetadata = (CommunityRoleParticipantMetadata) threadParticipant.A02().A00(CommunityRoleParticipantMetadata.A01);
        return (communityRoleParticipantMetadata != null ? communityRoleParticipantMetadata.A00 : null) == EnumC182658ij.A04;
    }
}
