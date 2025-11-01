package p000X;

import android.os.Process;
import com.facebook.backtrace.NativeBacktrace;

/* renamed from: X.0cE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13670cE implements InterfaceC13520by {
    public static final String[] A00 = {"android.", "java.", "dalvik.", "com.android.", "sun."};

    @Override // p000X.InterfaceC13520by
    public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
        if (!(abstractC13570c4 instanceof C13620c9) || stackTraceElementArr == null || stackTraceElementArr.length == 0) {
            return;
        }
        C13620c9 c13620c9 = (C13620c9) abstractC13570c4;
        StackTraceElement stackTraceElement = stackTraceElementArr[0];
        if (stackTraceElement.isNativeMethod()) {
            String className = stackTraceElement.getClassName();
            String[] strArr = A00;
            int i = 0;
            while (!className.startsWith(strArr[i])) {
                i++;
                if (i >= 5) {
                    c13620c9.A08 = NativeBacktrace.getBacktraceNative(Process.myPid(), 32, true, false);
                    return;
                }
            }
        }
    }

    @Override // p000X.InterfaceC13520by
    public void DHL() {
    }

    @Override // p000X.InterfaceC13520by
    public String getName() {
        return "native_stack";
    }
}
