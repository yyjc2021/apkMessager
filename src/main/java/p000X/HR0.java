package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.AdditionalActionsPage;
import com.facebook.messaging.integrity.frx.model.BlockPage;
import com.facebook.messaging.integrity.frx.model.EvidencePage;
import com.facebook.messaging.integrity.frx.model.EvidenceSearchPage;
import com.facebook.messaging.integrity.frx.model.FeedbackPage;
import com.facebook.messaging.integrity.frx.model.GroupMembersPage;
import com.facebook.messaging.integrity.frx.model.MarketplaceFeedbackPage;

/* loaded from: classes7.dex */
public interface HR0 {
    Object DKU(FbUserSession fbUserSession, AdditionalActionsPage additionalActionsPage);

    Object DKV(FbUserSession fbUserSession, BlockPage blockPage);

    Object DKW(FbUserSession fbUserSession, EvidencePage evidencePage);

    Object DKX(FbUserSession fbUserSession, FeedbackPage feedbackPage);

    Object DKY(FbUserSession fbUserSession, GroupMembersPage groupMembersPage);

    Object DKZ(FbUserSession fbUserSession, MarketplaceFeedbackPage marketplaceFeedbackPage);

    Object DLA(EvidenceSearchPage evidenceSearchPage);
}
