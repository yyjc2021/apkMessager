package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.feature.communitymessaging.threadinitparamsmetadata.MessengerCommunityThreadInitParamsMetadata;
import com.facebook.xapp.messaging.feature.communitymessaging.threadinitparamsmetadata.MessengerCommunityThreadInitParamsMetadataSpec;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.70f */
/* loaded from: classes4.dex */
public final class C1508670f {
    public final C273418w A00 = C273518x.A00(67851);

    public final boolean A00(ThreadKey threadKey, HeterogeneousMap heterogeneousMap) {
        Long l;
        C24750yX.A0G(heterogeneousMap, 1);
        if (threadKey.A17()) {
            C88E c88e = MessengerCommunityThreadInitParamsMetadataSpec.A00;
            MessengerCommunityThreadInitParamsMetadata messengerCommunityThreadInitParamsMetadata = (MessengerCommunityThreadInitParamsMetadata) heterogeneousMap.A00(C88E.A00);
            if (messengerCommunityThreadInitParamsMetadata != null && (l = messengerCommunityThreadInitParamsMetadata.A00) != null) {
                return ((C88W) C273418w.A0D(this.A00)).A00(l.longValue());
            }
        } else if (threadKey.A1L()) {
            this.A00.A00.get();
            return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343883672987893L);
        }
        return false;
    }
}
