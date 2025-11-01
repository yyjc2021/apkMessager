package org.pytorch;

import com.facebook.jni.HybridData;
import java.util.Map;
import p000X.C17950lL;
import p000X.OXS;

/* loaded from: classes9.dex */
public abstract class NativePeer implements OXS {
    public final HybridData mHybridData;

    static {
        C17950lL.loadLibrary("pytorch_jni");
        try {
            C17950lL.loadLibrary("torch-code-gen");
        } catch (Throwable unused) {
        }
    }

    public static native HybridData initHybrid(String str, Map map, int i);

    public static native HybridData initHybridAndroidAsset(String str, Object obj, int i);

    @Override // p000X.OXS
    public native IValue forward(IValue... iValueArr);

    @Override // p000X.OXS
    public native IValue runMethod(String str, IValue... iValueArr);
}
