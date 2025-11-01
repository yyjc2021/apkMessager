package org.pytorch;

import com.facebook.jni.HybridData;
import java.util.Map;
import p000X.AbstractC44813L6s;
import p000X.C17950lL;
import p000X.OXS;

/* loaded from: classes9.dex */
public class LiteNativePeer implements OXS {
    public HybridData mHybridData;

    static {
        AbstractC44813L6s.A0p();
        C17950lL.loadLibrary("pytorch_jni_lite");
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
