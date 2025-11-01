package org.pytorch.executorch.training;

import com.facebook.jni.HybridData;
import java.util.Map;
import org.pytorch.executorch.EValue;
import p000X.AbstractC44813L6s;
import p000X.C17950lL;

/* loaded from: classes9.dex */
public abstract class TrainingModule {
    public final HybridData mHybridData;

    static {
        AbstractC44813L6s.A0p();
        C17950lL.loadLibrary("executorch");
    }

    private native EValue[] executeForwardBackwardNative(String str, EValue... eValueArr);

    public static native HybridData initHybrid(String str, String str2);

    private native Map namedGradientsNative(String str);

    private native Map namedParametersNative(String str);
}
