package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.AdditionalActionsPage;
import com.facebook.messaging.integrity.frx.model.BlockPage;
import com.facebook.messaging.integrity.frx.model.EvidencePage;
import com.facebook.messaging.integrity.frx.model.EvidenceSearchPage;
import com.facebook.messaging.integrity.frx.model.FeedbackPage;
import com.facebook.messaging.integrity.frx.model.GroupMembersPage;
import com.facebook.messaging.integrity.frx.model.MarketplaceFeedbackPage;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gle, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35164Gle implements HR0 {
    public final /* synthetic */ FeedbackReportFragment A00;

    public C35164Gle(FeedbackReportFragment feedbackReportFragment) {
        this.A00 = feedbackReportFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    @Override // p000X.HR0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object DKU(FbUserSession fbUserSession, AdditionalActionsPage additionalActionsPage) {
        boolean z;
        FeedbackReportFragment feedbackReportFragment = this.A00;
        if (feedbackReportFragment.A0F == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadKey threadKey = feedbackReportFragment.A0M;
        ThreadSummary threadSummary = feedbackReportFragment.A0N;
        if (threadKey == null || (!(threadKey.A1L() || threadKey.A1P() || threadKey.A18()) || threadSummary == null)) {
            z = false;
        } else {
            z = true;
            if (feedbackReportFragment.A0W.size() != C2P5.A04(threadSummary).size() - 1) {
            }
        }
        GSC gsc = feedbackReportFragment.A0E;
        if (z) {
            if (gsc != null) {
                return gsc.A06(additionalActionsPage, FLF.A0G, FLF.A0J);
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (gsc != null) {
            return gsc.A05(additionalActionsPage, feedbackReportFragment.A0Q);
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    @Override // p000X.HR0
    public /* bridge */ /* synthetic */ Object DKV(FbUserSession fbUserSession, BlockPage blockPage) {
        return null;
    }

    @Override // p000X.HR0
    public /* bridge */ /* synthetic */ Object DKW(FbUserSession fbUserSession, EvidencePage evidencePage) {
        if (this.A00.A0E != null) {
            return GSC.A01(evidencePage, false);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.HR0
    public /* bridge */ /* synthetic */ Object DKX(FbUserSession fbUserSession, FeedbackPage feedbackPage) {
        return null;
    }

    @Override // p000X.HR0
    public /* bridge */ /* synthetic */ Object DKY(FbUserSession fbUserSession, GroupMembersPage groupMembersPage) {
        Integer numA01 = groupMembersPage.A01();
        Integer num = C0RG.A0C;
        FeedbackReportFragment feedbackReportFragment = this.A00;
        if (numA01 == num) {
            if (feedbackReportFragment.A0E != null) {
                return GSC.A02(groupMembersPage, feedbackReportFragment.A0W);
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        GSC gsc = feedbackReportFragment.A0E;
        if (gsc == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableList = feedbackReportFragment.A0R;
        if (immutableList != null) {
            return gsc.A07(immutableList);
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    @Override // p000X.HR0
    public /* bridge */ /* synthetic */ Object DKZ(FbUserSession fbUserSession, MarketplaceFeedbackPage marketplaceFeedbackPage) {
        return null;
    }

    @Override // p000X.HR0
    public /* bridge */ /* synthetic */ Object DLA(EvidenceSearchPage evidenceSearchPage) {
        if (this.A00.A0E == null) {
            throw AnonymousClass001.A0O();
        }
        ImmutableList immutableList = evidenceSearchPage.A00;
        C24750yX.A0C(immutableList);
        return GSC.A03(immutableList, evidenceSearchPage.A03);
    }
}
