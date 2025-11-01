package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class QKF {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public String A04;
    public Throwable A05;

    public static Throwable A00(QKF qkf) {
        Throwable th = qkf.A05;
        if (th != null) {
            return th;
        }
        RuntimeException runtimeExceptionA0T = AnonymousClass001.A0T(AbstractC10760Rg.A0H(qkf.A02, "Binder description: ", qkf.A04, " code: "));
        qkf.A05 = runtimeExceptionA0T;
        StackTraceElement[] stackTrace = runtimeExceptionA0T.getStackTrace();
        int i = 0;
        while (true) {
            int length = stackTrace.length;
            if (i >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i];
            if (!stackTraceElement.getClassName().equals(AnonymousClass000.A00(199)) || !stackTraceElement.getMethodName().equals("transact")) {
                i++;
            } else if (i != 0) {
                qkf.A05.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i, length));
            }
        }
        return qkf.A05;
    }
}
