package com.facebook.wearable.common.comms.hera.shared.host;

import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraProviderProxy;
import kotlin.jvm.functions.Function0;
import p000X.C0RQ;

/* loaded from: classes10.dex */
public final class HeraHostSharedImpl$init$engineConfig$2 extends C0RQ implements Function0 {
    public final /* synthetic */ HeraHostSharedImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeraHostSharedImpl$init$engineConfig$2(HeraHostSharedImpl heraHostSharedImpl) {
        super(0);
        this.this$0 = heraHostSharedImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final FeatureCameraProviderProxy invoke() {
        return this.this$0.cameraProviderProxyImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return this.this$0.cameraProviderProxyImpl;
    }
}
