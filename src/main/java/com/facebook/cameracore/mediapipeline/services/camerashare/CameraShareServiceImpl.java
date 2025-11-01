package com.facebook.cameracore.mediapipeline.services.camerashare;

import com.facebook.jni.HybridData;
import java.util.Map;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class CameraShareServiceImpl extends CameraShareService {
    public CameraShareServiceImpl() {
        super(initHybrid());
    }

    public static final native HybridData initHybrid();

    private final native void nativeSetDeeplinkTextureMap(Map map);

    private final native void nativeSetEffectArgumentsJSON(String str);

    @Override // com.facebook.cameracore.mediapipeline.services.camerashare.CameraShareService
    public void setDeeplinkTextureMap(Map map) {
        C24750yX.A0G(map, 0);
        nativeSetDeeplinkTextureMap(map);
    }

    @Override // com.facebook.cameracore.mediapipeline.services.camerashare.CameraShareService
    public void setEffectArgumentsJSON(String str) {
        C24750yX.A0G(str, 0);
        nativeSetEffectArgumentsJSON(str);
    }
}
