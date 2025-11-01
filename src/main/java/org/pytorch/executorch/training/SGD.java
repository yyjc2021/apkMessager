package org.pytorch.executorch.training;

import com.facebook.jni.HybridData;
import java.util.Map;
import p000X.AbstractC44813L6s;
import p000X.C17950lL;

/* loaded from: classes9.dex */
public abstract class SGD {
    public final HybridData mHybridData;

    static {
        AbstractC44813L6s.A0p();
        C17950lL.loadLibrary("executorch");
    }

    public static native HybridData initHybrid(Map map, double d, double d2, double d3, double d4, boolean z);

    private native void stepNative(Map map);
}
