package p000X;

import java.io.IOException;

/* renamed from: X.0Ip, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Ip extends C0Kd {
    public final ThreadLocal A00 = new ThreadLocal();
    public final ThreadLocal A01 = new ThreadLocal();

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C0Io();
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) throws IOException {
        C0Io c0Io = (C0Io) abstractC14600ds;
        AbstractC14690e1.A00(c0Io);
        try {
            ThreadLocal threadLocal = this.A01;
            C10080Oe c10080Oe = (C10080Oe) threadLocal.get();
            if (c10080Oe == null) {
                c10080Oe = new C10080Oe("/proc/self/stat");
                threadLocal.set(c10080Oe);
            }
            c10080Oe.A04();
            if (!c10080Oe.A02) {
                return false;
            }
            int i = 0;
            do {
                c10080Oe.A05();
                i++;
            } while (i < 13);
            c0Io.userTimeS = A00(c10080Oe);
            c0Io.systemTimeS = A00(c10080Oe);
            c0Io.childUserTimeS = A00(c10080Oe);
            c0Io.childSystemTimeS = A00(c10080Oe);
            ThreadLocal threadLocal2 = this.A00;
            if (threadLocal2.get() == null) {
                threadLocal2.set(new C0Io());
            }
            C0Io c0Io2 = (C0Io) threadLocal2.get();
            if (Double.compare(c0Io.userTimeS, c0Io2.userTimeS) < 0 || Double.compare(c0Io.systemTimeS, c0Io2.systemTimeS) < 0 || Double.compare(c0Io.childUserTimeS, c0Io2.childUserTimeS) < 0 || Double.compare(c0Io.childSystemTimeS, c0Io2.childSystemTimeS) < 0) {
                AbstractC09940Nm.A00("CpuMetricsCollector", AbstractC10760Rg.A0L(c0Io, "Cpu Time Decreased from ", c0Io2.toString(), " to "), null);
                return false;
            }
            c0Io2.A0A(c0Io);
            return true;
        } catch (C14670dz e) {
            AbstractC09940Nm.A00("CpuMetricsCollector", "Unable to parse CPU time field", e);
            return false;
        }
    }

    public static double A00(C10080Oe c10080Oe) {
        double dA03 = (c10080Oe.A03() * 1.0d) / AbstractC10090Of.A00;
        c10080Oe.A05();
        return dA03;
    }
}
