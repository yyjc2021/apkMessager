package com.facebook.wearable.common.comms.hera.shared.engine;

import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraApi;
import kotlin.jvm.functions.Function0;
import p000X.AnonymousClass001;
import p000X.C0RQ;
import p000X.C0RU;

/* loaded from: classes10.dex */
public final class HeraNativeHostCallEngine$cameraApi$2 extends C0RQ implements Function0 {
    public final /* synthetic */ HeraNativeHostCallEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeraNativeHostCallEngine$cameraApi$2(HeraNativeHostCallEngine heraNativeHostCallEngine) {
        super(0);
        this.this$0 = heraNativeHostCallEngine;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        invoke();
        throw C0RU.createAndThrow();
    }

    @Override // kotlin.jvm.functions.Function0
    public final FeatureCameraApi invoke() {
        throw AnonymousClass001.A0R("getEngine");
    }
}
