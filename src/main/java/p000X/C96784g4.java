package p000X;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.facebook.common.dextricks.jit.ScopedJitSuspend;
import com.facebook.common.jit.JitUtilsNative;

/* renamed from: X.4g4 */
/* loaded from: classes4.dex */
public final class C96784g4 implements InterfaceC17260k2 {
    public C96774g3 A00;
    public Runnable A01;

    @Override // p000X.InterfaceC17260k2
    public void Bw6(Context context) {
        C24750yX.A0G(context, 0);
        synchronized (C10010Nv.class) {
            ScopedJitSuspend scopedJitSuspend = C10010Nv.A00;
            if (scopedJitSuspend != null) {
                try {
                    try {
                        scopedJitSuspend.close();
                        AbstractC16560id.A03("GlobalJitSuspend", "Resuming JIT", new Object[0]);
                    } catch (Exception e) {
                        Log.e("GlobalJitSuspend", AbstractC16560id.A00("Failed to resume JIT", new Object[0]), e);
                    }
                    C10010Nv.A00 = null;
                } catch (Throwable th) {
                    C10010Nv.A00 = null;
                    throw th;
                }
            }
        }
        if (Build.VERSION.SDK_INT <= 28 && C056002b.A00(context).A2V && AbstractC17250jz.A02 && JitUtilsNative.PLATFORM_SUPPORTED) {
            JitUtilsNative.nativeStartJit();
        }
    }
}
