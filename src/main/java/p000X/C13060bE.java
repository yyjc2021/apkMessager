package p000X;

import android.app.ActivityThread;
import android.os.Process;
import android.os.SystemClock;
import java.io.File;

/* renamed from: X.0bE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13060bE extends AbstractC13010b9 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public boolean A0C;
    public boolean A0D;
    public final int A0E;
    public final File A0F;
    public final String A0G;
    public final boolean A0H;
    public final String A0I;
    public final boolean A0J;
    public final long[] A0K;

    private boolean A02(long[] jArr) {
        try {
            String strA00 = AbstractC13010b9.A00(AnonymousClass001.A0G(this.A0I));
            if (strA00 == null) {
                return false;
            }
            String[] strArrSplit = strA00.split("\\s+");
            jArr[0] = Long.parseLong(strArrSplit[9]);
            jArr[1] = Long.parseLong(strArrSplit[11]);
            jArr[2] = Long.parseLong(strArrSplit[13]);
            jArr[3] = Long.parseLong(strArrSplit[14]);
            jArr[4] = Long.parseLong(strArrSplit[41]);
            return true;
        } catch (Throwable unused) {
            this.A0D = false;
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0061, code lost:
    
        if ((r3 - (r5 * 10)) <= 0) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A03() {
        String strA0G;
        if (this.A0D) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long[] jArr = this.A0K;
            if (A02(jArr)) {
                long j = jArr[0];
                long j2 = jArr[1];
                long j3 = jArr[2];
                long j4 = super.A00;
                long j5 = jArr[3] * j4;
                long j6 = jArr[4] * j4;
                long j7 = jUptimeMillis - this.A09;
                this.A0B = j7;
                this.A04 = (int) ((j3 * j4) - this.A0A);
                this.A03 = (int) (j5 - this.A08);
                this.A00 = (int) (j6 - this.A05);
                this.A02 = (int) (j - this.A07);
                this.A01 = (int) (j2 - this.A06);
                if (this.A0H) {
                    long j8 = (((r4 + r5) + r2) * 1000) / j7;
                    long j9 = j8 / 10;
                    if (j9 <= 0) {
                    }
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                int i = this.A0E;
                if (this.A0J) {
                    strA0G = this.A0G;
                } else {
                    strA0G = AbstractC10760Rg.A0G(Process.getThreadPriority(i), this.A0G, "(", ")");
                }
                int i2 = (int) this.A0B;
                int i3 = this.A04;
                int i4 = this.A03;
                int i5 = this.A00;
                int i6 = this.A02;
                int i7 = this.A01;
                sbA0k.append("");
                if (i2 == 0) {
                    i2 = 1;
                }
                long j10 = i2;
                AbstractC13010b9.A01(sbA0k, i3 + i4 + i5, j10);
                sbA0k.append("% ");
                if (i >= 0) {
                    sbA0k.append(i);
                    sbA0k.append("/");
                }
                sbA0k.append(strA0G);
                sbA0k.append("\uff1a ");
                AbstractC13010b9.A01(sbA0k, i3, j10);
                sbA0k.append("% user + ");
                AbstractC13010b9.A01(sbA0k, i4, j10);
                sbA0k.append("% kernel");
                if (i5 > 0) {
                    sbA0k.append(" + ");
                    AbstractC13010b9.A01(sbA0k, i5, j10);
                    sbA0k.append("% iowait");
                }
                if (i6 > 0 || i7 > 0) {
                    sbA0k.append(" / faults\uff1a");
                    if (i6 > 0) {
                        sbA0k.append(" ");
                        sbA0k.append(i6);
                        sbA0k.append(" minor");
                    }
                    if (i7 > 0) {
                        sbA0k.append(" ");
                        sbA0k.append(i7);
                        sbA0k.append(" major");
                    }
                }
                sbA0k.append("\n");
                sbA0k.setLength(sbA0k.length() - 1);
                return sbA0k.toString();
            }
        }
        return null;
    }

    public void A04() {
        if (this.A0D) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long[] jArr = this.A0K;
            if (A02(jArr)) {
                long j = jArr[0];
                long j2 = jArr[1];
                long j3 = jArr[2];
                long j4 = super.A00;
                long j5 = j3 * j4;
                long j6 = jArr[3] * j4;
                long j7 = jArr[4] * j4;
                if (this.A0C) {
                    this.A07 = j;
                    this.A06 = j2;
                    this.A0A = j5;
                    this.A08 = j6;
                } else {
                    this.A09 = jUptimeMillis;
                    this.A0A = j5;
                    this.A08 = j6;
                    this.A07 = j;
                    this.A06 = j2;
                }
                this.A05 = j7;
                this.A0C = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C13060bE(int i) {
        boolean z;
        this.A0K = new long[5];
        this.A0C = true;
        int iMyPid = Process.myPid();
        this.A0E = i;
        String strA0q = AbstractC10760Rg.A0q("/proc/", "/task/", "/stat", iMyPid, i);
        this.A0I = strA0q;
        File fileA0G = AnonymousClass001.A0G(strA0q);
        this.A0F = fileA0G;
        if (fileA0G.exists()) {
            z = fileA0G.canRead();
        }
        this.A0D = z;
        String str = "<unknown>";
        if (i == Process.myPid()) {
            str = "main";
        } else {
            try {
                String strA00 = AbstractC13010b9.A00(AnonymousClass001.A0G(AbstractC10760Rg.A0q("/proc/", "/task/", "/comm", Process.myPid(), i)));
                if (strA00 != null) {
                    str = strA00;
                }
            } catch (Throwable unused) {
            }
        }
        this.A0G = str;
        this.A0H = i != iMyPid;
        this.A0J = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C13060bE() {
        boolean z;
        String processName;
        this.A0K = new long[5];
        this.A0C = true;
        int iMyPid = Process.myPid();
        this.A0E = iMyPid;
        String strA0i = AbstractC10760Rg.A0i("/proc/", "/stat", iMyPid);
        this.A0I = strA0i;
        File fileA0G = AnonymousClass001.A0G(strA0i);
        this.A0F = fileA0G;
        if (fileA0G.exists()) {
            z = fileA0G.canRead();
        }
        this.A0D = z;
        ActivityThread activityThreadCurrentActivityThread = ActivityThread.currentActivityThread();
        if (activityThreadCurrentActivityThread != null) {
            try {
                if (activityThreadCurrentActivityThread.getProcessName() != null) {
                    processName = activityThreadCurrentActivityThread.getProcessName();
                } else {
                    processName = "<unknown>";
                }
            } catch (NullPointerException unused) {
                processName = "system_server";
            }
        }
        this.A0G = processName;
        this.A0H = false;
        this.A0J = true;
    }
}
