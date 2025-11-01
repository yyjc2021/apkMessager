package p000X;

import android.os.Process;
import android.os.SystemClock;
import java.io.File;

/* renamed from: X.0bH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13090bH extends AbstractC13010b9 {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public boolean A04;
    public boolean A05;
    public final long[] A06;
    public final String A07;

    public static boolean A02(C13090bH c13090bH, long[] jArr) {
        try {
            String strA00 = AbstractC13010b9.A00(AnonymousClass001.A0G(c13090bH.A07));
            if (strA00 == null) {
                return false;
            }
            String[] strArrSplit = strA00.split("\\s+");
            jArr[0] = Long.parseLong(strArrSplit[0]);
            jArr[1] = Long.parseLong(strArrSplit[1]);
            jArr[2] = Long.parseLong(strArrSplit[2]);
            return true;
        } catch (Throwable unused) {
            c13090bH.A05 = false;
            return false;
        }
    }

    public String A03() {
        if (!this.A05) {
            return null;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long[] jArr = this.A06;
        if (!A02(this, jArr)) {
            return null;
        }
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = j - this.A01;
        long j5 = j2 - this.A02;
        long j6 = j3 - this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(j4);
        sbA0k.append(',');
        sbA0k.append(j5);
        sbA0k.append(',');
        sbA0k.append(j6);
        sbA0k.append(',');
        sbA0k.append(jUptimeMillis - this.A03);
        return sbA0k.toString();
    }

    public void A04() {
        if (this.A05) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long[] jArr = this.A06;
            if (A02(this, jArr)) {
                long j = jArr[0];
                long j2 = jArr[1];
                long j3 = jArr[2];
                if (this.A04) {
                    this.A01 = j;
                    this.A02 = j2;
                    this.A00 = j3;
                } else {
                    this.A03 = jUptimeMillis;
                    this.A01 = j;
                    this.A02 = j2;
                    this.A00 = j3;
                }
                this.A04 = false;
            }
        }
    }

    public C13090bH(int i) {
        this.A06 = new long[3];
        this.A04 = true;
        String strA0q = AbstractC10760Rg.A0q("/proc/", "/task/", "/schedstat", Process.myPid(), i);
        this.A07 = strA0q;
        File fileA0G = AnonymousClass001.A0G(strA0q);
        this.A05 = fileA0G.exists() && fileA0G.canRead();
    }

    public C13090bH() {
        this.A06 = new long[3];
        this.A04 = true;
        String strA0i = AbstractC10760Rg.A0i("/proc/", "/schedstat", Process.myPid());
        this.A07 = strA0i;
        File fileA0G = AnonymousClass001.A0G(strA0i);
        this.A05 = fileA0G.exists() && fileA0G.canRead();
    }
}
