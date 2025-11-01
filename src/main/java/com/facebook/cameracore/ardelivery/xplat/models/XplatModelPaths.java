package com.facebook.cameracore.ardelivery.xplat.models;

import com.facebook.cameracore.ardelivery.model.ModelPathsHolder;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import p000X.C24750yX;
import p000X.C48303Myv;

/* loaded from: classes9.dex */
public final class XplatModelPaths {
    public final C48303Myv aRModelPaths = new C48303Myv();

    public final C48303Myv getARModelPaths() {
        return this.aRModelPaths;
    }

    public final void setModelPaths(int i, ModelPathsHolder modelPathsHolder) {
        VersionedCapability versionedCapabilityFromXplatValue = VersionedCapability.fromXplatValue(i);
        if (versionedCapabilityFromXplatValue != null) {
            C48303Myv c48303Myv = this.aRModelPaths;
            if (modelPathsHolder != null) {
                c48303Myv.A00.put(versionedCapabilityFromXplatValue, modelPathsHolder);
            }
        }
    }

    public final void setSparkVisionModelPath(String str, String str2) {
        C24750yX.A0I(str, str2);
        this.aRModelPaths.A01.put(str, str2);
    }
}
