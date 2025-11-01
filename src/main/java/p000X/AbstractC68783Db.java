package p000X;

import com.facebook.messaging.communitymessaging.enablement.threadsummary.model.CommunityEnablementMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.3Db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC68783Db {
    public static final boolean A00(HeterogeneousMap heterogeneousMap) {
        CommunityEnablementMetadata communityEnablementMetadata = (CommunityEnablementMetadata) heterogeneousMap.A00(CommunityEnablementMetadata.A03);
        return communityEnablementMetadata != null && communityEnablementMetadata.A01;
    }
}
