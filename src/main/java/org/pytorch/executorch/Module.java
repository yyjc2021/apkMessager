package org.pytorch.executorch;

import android.util.Log;
import com.facebook.jni.HybridData;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import p000X.AbstractC44813L6s;
import p000X.C17950lL;

/* loaded from: classes9.dex */
public class Module {
    public static final Module $redex_init_class = null;
    public HybridData mHybridData;
    public Lock mLock;
    public Map mMethodMetadata;

    static {
        AbstractC44813L6s.A0p();
        C17950lL.loadLibrary("executorch");
    }

    private native EValue[] executeNative(String str, EValue... eValueArr);

    private native String[] getUsedBackends(String str);

    public static native HybridData initHybrid(String str, int i, int i2);

    private native int loadMethodNative(String str);

    private native String[] readLogBufferNative();

    public static native String[] readLogBufferStaticNative();

    public native boolean etdump();

    public EValue[] forward(EValue... eValueArr) {
        EValue[] eValueArrExecuteNative;
        try {
            this.mLock.lock();
            if (this.mHybridData.isValid()) {
                eValueArrExecuteNative = executeNative("forward", eValueArr);
            } else {
                Log.e("ExecuTorch", "Attempt to use a destroyed module");
                eValueArrExecuteNative = new EValue[0];
            }
            return eValueArrExecuteNative;
        } finally {
            this.mLock.unlock();
        }
    }

    public native String[] getMethods();
}
