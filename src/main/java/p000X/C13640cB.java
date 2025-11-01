package p000X;

import java.lang.ref.WeakReference;

/* renamed from: X.0cB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13640cB implements InterfaceC13520by {
    public static WeakReference A00;

    @Override // p000X.InterfaceC13520by
    public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
        Thread thread;
        WeakReference weakReference = A00;
        if (weakReference == null || (thread = (Thread) weakReference.get()) == null) {
            return;
        }
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if ("runAndGet".equals(stackTraceElement.getMethodName())) {
                StackTraceElement[] stackTrace = thread.getStackTrace();
                C13620c9 c13620c9 = (C13620c9) abstractC13570c4;
                int length = stackTrace.length;
                String[] strArr = new String[length];
                for (int i = 0; i < length; i++) {
                    strArr[i] = stackTrace[i].toString();
                }
                c13620c9.A07 = thread.getName();
                c13620c9.A0E = strArr;
                return;
            }
        }
    }

    @Override // p000X.InterfaceC13520by
    public void DHL() {
    }

    @Override // p000X.InterfaceC13520by
    public String getName() {
        return "litho_layout_thread";
    }
}
