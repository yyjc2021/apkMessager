package com.facebook.wearable.common.comms.hera.shared.host;

import com.meta.wearable.comms.calling.hera.engine.video.FeatureVideoProxy;
import java.util.Set;
import p000X.AbstractC165607oQ;
import p000X.AbstractC42681u7;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class HeraHostSharedImpl$videoProxyImpl$1 extends FeatureVideoProxy {
    public final Set participantsWithActiveVideo = AbstractC165607oQ.A1B();
    public final /* synthetic */ HeraHostSharedImpl this$0;

    public HeraHostSharedImpl$videoProxyImpl$1(HeraHostSharedImpl heraHostSharedImpl) {
        this.this$0 = heraHostSharedImpl;
    }

    @Override // com.meta.wearable.comms.calling.hera.engine.video.FeatureVideoProxy
    public void onParticipantVideoUpdated(String str, String str2, boolean z) {
        C24750yX.A0G(str2, 1);
        HeraHostSharedImpl heraHostSharedImpl = this.this$0;
        AbstractC42681u7.A02(null, null, new C0322x2d541548(heraHostSharedImpl, null, z, this, str2, heraHostSharedImpl), heraHostSharedImpl.scope, 3);
    }
}
