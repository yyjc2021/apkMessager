package p000X;

import android.content.Context;
import android.os.SystemClock;
import android.util.AndroidRuntimeException;
import java.lang.reflect.Constructor;

/* renamed from: X.4da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95484da extends AbstractC23570vN implements InterfaceC17040jX {
    public long A00;
    public StackTraceElement[] A01;
    public final Context A02;
    public final C0N1 A03;
    public final boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C95484da(C0LY c0ly) {
        boolean z;
        super(c0ly);
        this.A01 = null;
        this.A00 = 0L;
        this.A03 = new C50886OgN(this, 3);
        this.A02 = ((C0K2) c0ly).A01;
        if (AbstractC93734aB.A0T(this) != null) {
            AbstractC93764aE.A0g();
            z = C18N.A1X(C1CO.A08(), 36316787461860973L);
        }
        this.A04 = z;
    }

    @Override // p000X.InterfaceC17040jX
    public void BR5(Thread thread, Throwable th) {
        AndroidRuntimeException androidRuntimeException;
        if (th == null || th.getMessage() == null || !th.getMessage().startsWith("Bad notification posted")) {
            return;
        }
        String message = th.getMessage();
        long jUptimeMillis = SystemClock.uptimeMillis();
        StackTraceElement[] stackTraceElementArr = this.A01;
        if (stackTraceElementArr != null) {
            long j = this.A00;
            long j2 = jUptimeMillis - j;
            if (j2 <= 120000) {
                int length = stackTraceElementArr.length;
                int i = 6;
                int i2 = length - 6;
                if (i2 > 0) {
                    StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[i2];
                    int i3 = 0;
                    while (i < length) {
                        stackTraceElementArr2[i3] = stackTraceElementArr[i];
                        i++;
                        i3++;
                    }
                    StringBuilder sbA0o = AnonymousClass001.A0o(message);
                    sbA0o.append("\nCurrent UptimeMs=");
                    sbA0o.append(jUptimeMillis);
                    sbA0o.append("\nLast UptimeMs for enqueueNotificationWithTag=");
                    sbA0o.append(j);
                    sbA0o.append("(+");
                    sbA0o.append(j2);
                    sbA0o.append("ms)");
                    C7Xq c7Xq = C7Xq.A01;
                    if (c7Xq == null) {
                        c7Xq = new C7Xq();
                        C7Xq.A01 = c7Xq;
                    }
                    String string = sbA0o.toString();
                    Constructor constructor = c7Xq.A00;
                    if (constructor == null) {
                        androidRuntimeException = new AndroidRuntimeException(string);
                    } else {
                        try {
                            androidRuntimeException = (AndroidRuntimeException) constructor.newInstance(string);
                        } catch (Throwable unused) {
                            androidRuntimeException = new AndroidRuntimeException(string);
                        }
                    }
                    androidRuntimeException.setStackTrace(stackTraceElementArr2);
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        androidRuntimeException.initCause(cause);
                    }
                    th.initCause(androidRuntimeException);
                }
            }
        }
    }

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "BadNotificationDebugger";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (this.A04) {
            AbstractC057302p.A01(this.A03);
            AbstractC057302p.A00(this.A02, "notification");
            C17000jT.A03(this, 100);
        }
    }
}
