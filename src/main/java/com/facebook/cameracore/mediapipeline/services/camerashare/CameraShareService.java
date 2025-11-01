package com.facebook.cameracore.mediapipeline.services.camerashare;

import com.facebook.jni.HybridData;
import java.util.Map;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public abstract class CameraShareService {
    public final HybridData hybridData;

    public CameraShareService(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.hybridData = hybridData;
    }

    public abstract void setDeeplinkTextureMap(Map map);

    public abstract void setEffectArgumentsJSON(String str);
}
