package p000X;

import android.app.ActivityManager;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;

/* renamed from: X.0dT */
/* loaded from: classes.dex */
public abstract class AbstractC14360dT implements InterfaceC14350dS {
    public static ActivityManager A0J;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public ActivityManager.MemoryInfo A0C;
    public C14330dQ A0D;
    public C065206m A0E;
    public C16830j8 A0F;
    public String A0G;
    public boolean A0H;
    public boolean A0I;

    public void A03() {
        this.A0I = false;
        this.A0H = false;
        this.A02 = -1;
        this.A00 = -1;
        this.A01 = -1;
        this.A0G = "not set";
        this.A07 = -1L;
        this.A0A = -1L;
        this.A09 = -1L;
        this.A08 = -1L;
        this.A0B = -1L;
        this.A03 = -1L;
        this.A04 = -1L;
        this.A05 = -1L;
        this.A0E = null;
        this.A0C = null;
        this.A0D = null;
        this.A0F = null;
    }

    @Override // p000X.InterfaceC14350dS
    public void AVm() {
        int iMyTid = Process.myTid();
        this.A02 = iMyTid;
        this.A00 = Process.getThreadPriority(iMyTid);
        this.A07 = Process.getElapsedCpuTime();
        this.A0A = SystemClock.currentThreadTimeMillis();
        this.A0I = true;
        this.A0H = false;
        long[] jArrA01 = AbstractC14420dZ.A01("/proc/self/stat");
        this.A09 = jArrA01[0];
        this.A08 = jArrA01[2];
        this.A06 = jArrA01[5];
        this.A0B = AbstractC14420dZ.A01(AbstractC10760Rg.A0i("/proc/self/task/", "/stat", Process.myTid()))[2];
        C14430da c14430daA00 = AbstractC14440db.A00();
        this.A03 = c14430daA00.A00;
        this.A04 = c14430daA00.A02;
        this.A05 = c14430daA00.A04;
        this.A0D = AbstractC14320dP.A00();
        this.A0F = new C16830j8(C20050pB.A08.size());
        this.A0I = true;
        this.A0H = false;
        this.A01 = -1;
        this.A0I = true;
        this.A0H = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0112  */
    @Override // p000X.InterfaceC14350dS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AVn() {
        long j;
        String str;
        int i;
        if (!this.A0I || this.A0H) {
            return;
        }
        int iMyTid = Process.myTid();
        this.A01 = Process.getThreadPriority(iMyTid);
        this.A07 = Process.getElapsedCpuTime() - this.A07;
        if (iMyTid == this.A02) {
            this.A0A = SystemClock.currentThreadTimeMillis() - this.A0A;
            j = AbstractC14420dZ.A01(AbstractC10760Rg.A0i("/proc/self/task/", "/stat", Process.myTid()))[2] - this.A0B;
        } else {
            this.A02 = -1;
            j = -1;
            this.A0A = -1L;
        }
        this.A0B = j;
        if (this.A07 < 0 || (this.A0H && this.A02 != -1 && this.A0A < 0)) {
            str = "LitePerfStats";
            i = 5;
        } else {
            long j2 = -1;
            if (this.A03 != -1 || this.A04 != -1 || this.A05 != -1) {
                C14430da c14430daA00 = AbstractC14440db.A00();
                long j3 = this.A03;
                if (j3 != -1) {
                    long j4 = c14430daA00.A00;
                    if (j4 != -1) {
                        this.A03 = j4 - j3;
                    } else {
                        this.A03 = -1L;
                    }
                    long j5 = this.A04;
                    if (j5 != -1) {
                        long j6 = c14430daA00.A02;
                        if (j6 != -1) {
                            this.A04 = j6 - j5;
                        } else {
                            this.A04 = -1L;
                        }
                        long j7 = this.A05;
                        if (j7 != -1) {
                            long j8 = c14430daA00.A04;
                            if (j8 != -1) {
                                j2 = j8 - j7;
                            }
                        }
                        this.A05 = j2;
                    }
                }
            }
            long[] jArrA01 = AbstractC14420dZ.A01("/proc/self/stat");
            this.A09 = jArrA01[0] - this.A09;
            this.A08 = jArrA01[2] - this.A08;
            i = 5;
            this.A06 = jArrA01[5] - this.A06;
            this.A0E = new C065206m();
            this.A0F = new C16830j8(C20050pB.A08.size());
            C14330dQ c14330dQ = this.A0D;
            if (c14330dQ != null) {
                C14330dQ c14330dQA00 = AbstractC14320dP.A00();
                this.A0D = c14330dQA00 != null ? c14330dQA00.A00(c14330dQ) : null;
            }
            if (this.A08 >= 0 && this.A09 >= 0 && (!this.A0H || this.A02 == -1 || this.A0B >= 0)) {
                if (A0J != null) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    this.A0C = memoryInfo;
                    ActivityManager activityManager = A0J;
                    if (activityManager != null) {
                        activityManager.getMemoryInfo(memoryInfo);
                    }
                }
                this.A0H = true;
                return;
            }
            str = "LitePerfStats";
        }
        if (Log.isLoggable(str, i)) {
            Log.w(str, "Negative values detected for PerfStats, discarding stats.");
        }
    }

    public AbstractC14360dT() {
        A03();
    }
}
