package com.facebook.cameracore.ardelivery.model;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.HashMap;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C9ZA;

/* loaded from: classes9.dex */
public class ModelPathsHolder {
    public static final String TAG = "ModelPathsHolder";
    public static final int UNKNOWN_VERSION = -1;
    public final VersionedCapability mCapability;
    public final Map mModelPaths;
    public final int mVersion;

    public ModelPathsHolder(VersionedCapability versionedCapability, int i, Map map) {
        this.mCapability = versionedCapability;
        this.mVersion = i;
        this.mModelPaths = map;
    }

    public static ModelPathsHolder create(int i, int i2, int[] iArr, String[] strArr) {
        HashMap mapA0w = AnonymousClass001.A0w();
        for (int i3 = 0; i3 < iArr.length; i3++) {
            mapA0w.put(C9ZA.values()[iArr[i3]], strArr[i3]);
        }
        return new ModelPathsHolder(VersionedCapability.fromXplatValue(i), i2, mapA0w);
    }

    public VersionedCapability getCapability() {
        return this.mCapability;
    }

    public String getModelPath(C9ZA c9za) {
        String strA0c = AnonymousClass001.A0c(c9za, this.mModelPaths);
        if (strA0c == null) {
            C18960nH.A0G(TAG, StringFormatUtil.formatStrLocaleSafe("Failed to get model path for model asset type: %s, for capability: %s", c9za.name(), this.mCapability.name()));
        }
        return strA0c;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public boolean modelPathsExists(C9ZA c9za) {
        return this.mModelPaths.containsKey(c9za);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ModelPathsHolder{mCapability=");
        sbA0k.append(this.mCapability);
        sbA0k.append(", mVersion=");
        sbA0k.append(this.mVersion);
        sbA0k.append(", mModelPaths=");
        sbA0k.append(this.mModelPaths);
        return AnonymousClass001.A0f(sbA0k);
    }
}
