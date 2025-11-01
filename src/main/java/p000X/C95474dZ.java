package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.util.AndroidRuntimeException;
import java.lang.reflect.Constructor;

/* renamed from: X.4dZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95474dZ extends AbstractC23570vN implements InterfaceC17040jX {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public Intent A04;
    public StackTraceElement[] A05;
    public final Context A06;
    public final C0N1 A07;
    public final boolean A08;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C95474dZ(C0LY c0ly) {
        boolean z;
        super(c0ly);
        this.A05 = null;
        this.A03 = 0L;
        this.A02 = 0L;
        this.A00 = 0L;
        this.A01 = 0L;
        this.A04 = null;
        this.A07 = new C50886OgN(this, 5);
        this.A06 = ((C0K2) c0ly).A01;
        if (AbstractC93734aB.A0T(this) != null) {
            AbstractC93764aE.A0g();
            z = C18N.A1X(C1CO.A08(), 36316787461926510L);
        }
        this.A08 = z;
    }

    @Override // p000X.InterfaceC17040jX
    public void BR5(Thread thread, Throwable th) {
        AndroidRuntimeException androidRuntimeException;
        if (th == null || th.getMessage() == null || !th.getMessage().startsWith("Context.startForegroundService()")) {
            return;
        }
        String message = th.getMessage();
        long jUptimeMillis = SystemClock.uptimeMillis();
        StackTraceElement[] stackTraceElementArr = this.A05;
        if (stackTraceElementArr != null) {
            long j = this.A03;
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
                    sbA0o.append("\nLast UptimeMs for startService=");
                    sbA0o.append(j);
                    sbA0o.append("(+");
                    sbA0o.append(j2);
                    sbA0o.append("ms)");
                    long j3 = this.A00;
                    if (j3 > j) {
                        AbstractC93744aC.A1Q(", onCreate=", "(+", sbA0o, j3);
                        sbA0o.append(jUptimeMillis - j3);
                        sbA0o.append("ms)");
                    }
                    long j4 = this.A01;
                    if (j4 > j) {
                        AbstractC93744aC.A1Q(", onStartCommand=", "(+", sbA0o, j4);
                        sbA0o.append(jUptimeMillis - j4);
                        sbA0o.append("ms)");
                    }
                    long j5 = this.A02;
                    if (j5 > j) {
                        AbstractC93744aC.A1Q(", setServiceForeground=", "(+", sbA0o, j5);
                        sbA0o.append(jUptimeMillis - j5);
                        sbA0o.append("ms)");
                    }
                    Intent intent = this.A04;
                    if (intent != null) {
                        sbA0o.append("\nIntent action=");
                        sbA0o.append(intent.getAction());
                        sbA0o.append(C18M.A00(260));
                        sbA0o.append(this.A04.getComponent());
                    }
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
                    Intent intent2 = this.A04;
                    if (intent2 != null && intent2.getComponent() != null) {
                        ComponentName component = this.A04.getComponent();
                        RuntimeException runtimeException = new RuntimeException();
                        String className = component.getClassName();
                        String shortClassName = component.getShortClassName();
                        int iLastIndexOf = shortClassName.lastIndexOf(46);
                        if (iLastIndexOf != -1) {
                            shortClassName = shortClassName.substring(iLastIndexOf + 1);
                        }
                        runtimeException.setStackTrace(new StackTraceElement[]{new StackTraceElement(className, "startForeground", AbstractC10760Rg.A0Z(shortClassName, ".java"), -1)});
                        androidRuntimeException.initCause(runtimeException);
                    }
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
        return "ForegroundServiceDebugger";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (this.A08) {
            AbstractC057302p.A01(this.A07);
            AbstractC057302p.A00(this.A06, "activity");
            C17000jT.A03(this, 100);
        }
    }
}
