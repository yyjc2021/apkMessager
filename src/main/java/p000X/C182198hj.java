package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.commmunitymessaging.role.participantmetadata.CommunityRoleParticipantMetadata;

/* renamed from: X.8hj */
/* loaded from: classes5.dex */
public final class C182198hj {
    public final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary, UserKey userKey) {
        if (threadSummary == null || userKey == null) {
            return false;
        }
        AbstractC29061Hl.A06(fbUserSession, 16774);
        ThreadParticipant threadParticipantA04 = C2NJ.A04(threadSummary, userKey);
        if (threadParticipantA04 == null) {
            return false;
        }
        CommunityRoleParticipantMetadata communityRoleParticipantMetadata = (CommunityRoleParticipantMetadata) threadParticipantA04.A02().A00(CommunityRoleParticipantMetadata.A01);
        return (communityRoleParticipantMetadata != null ? communityRoleParticipantMetadata.A00 : null) == EnumC182658ij.A04;
    }
}
