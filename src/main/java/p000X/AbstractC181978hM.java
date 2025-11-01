package p000X;

import com.facebook.messaging.communitymessaging.takedown.threadsummary.model.CommunityTakeDownMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.8hM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC181978hM {
    public static final boolean A00(HeterogeneousMap heterogeneousMap) {
        CommunityTakeDownMetadata communityTakeDownMetadata;
        if (heterogeneousMap == null || (communityTakeDownMetadata = (CommunityTakeDownMetadata) heterogeneousMap.A00(CommunityTakeDownMetadata.A03)) == null) {
            return false;
        }
        return communityTakeDownMetadata.A00;
    }

    public static final boolean A01(HeterogeneousMap heterogeneousMap) {
        CommunityTakeDownMetadata communityTakeDownMetadata;
        if (heterogeneousMap == null || (communityTakeDownMetadata = (CommunityTakeDownMetadata) heterogeneousMap.A00(CommunityTakeDownMetadata.A03)) == null) {
            return false;
        }
        return communityTakeDownMetadata.A01;
    }
}
