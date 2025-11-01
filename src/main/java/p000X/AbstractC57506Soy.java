package p000X;

import com.facebook.messaging.communitymessaging.communitynotificationsettings.threadsummary.model.CommunityMutedMetadata;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.invitestatus.CommunityInviteStatusMetadata;

/* renamed from: X.Soy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57506Soy {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(ThreadSummary threadSummary) {
        boolean z;
        boolean z2;
        C24750yX.A0G(threadSummary, 0);
        HeterogeneousMap heterogeneousMapB06 = threadSummary.B06();
        CommunityMutedMetadata communityMutedMetadata = (CommunityMutedMetadata) heterogeneousMapB06.A00(CommunityMutedMetadata.A01);
        if (communityMutedMetadata != null) {
            z = communityMutedMetadata.A00 == 0;
        }
        CommunityInviteStatusMetadata communityInviteStatusMetadata = (CommunityInviteStatusMetadata) heterogeneousMapB06.A00(CommunityInviteStatusMetadata.A02);
        if (communityInviteStatusMetadata != null) {
            z2 = communityInviteStatusMetadata.A00 == EnumC182918jA.A03.value;
        }
        return (z || z2) ? false : true;
    }
}
