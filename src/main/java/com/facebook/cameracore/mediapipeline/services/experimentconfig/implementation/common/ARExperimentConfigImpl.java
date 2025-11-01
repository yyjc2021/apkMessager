package com.facebook.cameracore.mediapipeline.services.experimentconfig.implementation.common;

import com.facebook.cameracore.mediapipeline.services.experimentconfig.interfaces.ARExperimentConfig;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.jni.HybridData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.AbstractC47617MlM;
import p000X.C0RG;
import p000X.C18O;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C8Ea;
import p000X.C9Z9;
import p000X.InterfaceC90164Io;

/* loaded from: classes9.dex */
public final class ARExperimentConfigImpl extends ARExperimentConfig {
    public final C8Ea arExperimentUtil;

    public ARExperimentConfigImpl(C8Ea c8Ea) {
        this.mHybridData = initHybrid();
        this.arExperimentUtil = c8Ea;
    }

    private final native HybridData initHybrid();

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    @Override // com.facebook.cameracore.mediapipeline.services.experimentconfig.interfaces.ARExperimentConfig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean getBool(int i, boolean z) {
        C9Z9 c9z9;
        C8Ea c8Ea = this.arExperimentUtil;
        if (c8Ea == null) {
            return z;
        }
        if (i >= 0) {
            C9Z9[] c9z9Arr = AbstractC47617MlM.A00;
            c9z9 = i < c9z9Arr.length ? c9z9Arr[i] : C9Z9.A03;
        }
        return c8Ea.A00(c9z9, z);
    }

    @Override // com.facebook.cameracore.mediapipeline.services.experimentconfig.interfaces.ARExperimentConfig
    public boolean getBoolWithoutLogging(int i, boolean z) {
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    @Override // com.facebook.cameracore.mediapipeline.services.experimentconfig.interfaces.ARExperimentConfig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public double getDouble(int i, double d) {
        if (this.arExperimentUtil != null) {
            if (i >= 0) {
                Integer[] numArr = AbstractC47617MlM.A01;
                Integer num = i < numArr.length ? numArr[i] : C0RG.A00;
                C24750yX.A0G(num, 0);
                if (num == C0RG.A0C) {
                    C1BN.A0A();
                    return ((MobileConfigUnsafeContext) C1CO.A08()).AkK(37163939696411237L, d);
                }
            }
        }
        return d;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    @Override // com.facebook.cameracore.mediapipeline.services.experimentconfig.interfaces.ARExperimentConfig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long getLong(int i, long j) {
        long j2;
        if (this.arExperimentUtil != null) {
            if (i >= 0) {
                Integer[] numArr = AbstractC47617MlM.A02;
                Integer num = i < numArr.length ? numArr[i] : C0RG.A00;
                C24750yX.A0G(num, 0);
                if (num != C0RG.A00) {
                    C1BN.A0A();
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    switch (num.intValue()) {
                        case 1:
                            return 2L;
                        case 2:
                            j2 = 36596273867918460L;
                            break;
                        case 3:
                            return OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_ATTEMPTED;
                        case 18:
                            j2 = 36600766403712557L;
                            break;
                        case 19:
                            j2 = 36602119318411382L;
                            break;
                        case 20:
                            j2 = 36598309682483692L;
                            break;
                    }
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).AxJ(j2, j);
                }
            }
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    @Override // com.facebook.cameracore.mediapipeline.services.experimentconfig.interfaces.ARExperimentConfig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getString(int i, String str) {
        Integer num;
        C24750yX.A0G(str, 1);
        if (this.arExperimentUtil == null) {
            return str;
        }
        if (i >= 0) {
            Integer[] numArr = AbstractC47617MlM.A03;
            num = i < numArr.length ? numArr[i] : C0RG.A00;
        }
        C24750yX.A0G(num, 0);
        if (num == C0RG.A00) {
            return str;
        }
        C1BN.A0A();
        return num.intValue() == 2 ? C18O.A0k(C1CO.A08(), 36877834744038226L) : str;
    }

    public ARExperimentConfigImpl() {
        this(null);
    }
}
