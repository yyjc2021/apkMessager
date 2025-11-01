package p000X;

import android.os.SystemClock;
import androidx.media3.common.util.Util;

/* renamed from: X.Qz2, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54250Qz2 implements InterfaceC132566Lj {
    public long A09 = -9223372036854775807L;
    public long A0B = -9223372036854775807L;
    public long A0A = -9223372036854775807L;
    public long A04 = -9223372036854775807L;
    public float A07 = 0.97f;
    public float A01 = 1.03f;
    public float A00 = 1.0f;
    public long A08 = -9223372036854775807L;
    public long A03 = -9223372036854775807L;
    public long A02 = -9223372036854775807L;
    public long A06 = -9223372036854775807L;
    public long A05 = -9223372036854775807L;

    private void A00() {
        long j = this.A09;
        if (j != -9223372036854775807L) {
            long j2 = this.A0B;
            if (j2 != -9223372036854775807L) {
                j = j2;
            }
            long j3 = this.A0A;
            if (j3 != -9223372036854775807L && j < j3) {
                j = j3;
            }
            long j4 = this.A04;
            if (j4 != -9223372036854775807L && j > j4) {
                j = j4;
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.A03 != j) {
            this.A03 = j;
            this.A02 = j;
            this.A06 = -9223372036854775807L;
            this.A05 = -9223372036854775807L;
            this.A08 = -9223372036854775807L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf  */
    @Override // p000X.InterfaceC132566Lj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float AY8(long j, long j2) {
        long jMax;
        long jAbs;
        long jMax2;
        long j3;
        long j4;
        if (this.A09 == -9223372036854775807L) {
            return 1.0f;
        }
        long j5 = j - j2;
        long j6 = this.A06;
        if (j6 == -9223372036854775807L) {
            this.A06 = j5;
            jMax = j5;
            jAbs = 0;
        } else {
            float f = 1.0f - 0.999f;
            jMax = Math.max(j5, (long) ((j6 * 0.999f) + (j5 * f)));
            this.A06 = jMax;
            jAbs = (long) ((this.A05 * 0.999f) + (f * Math.abs(j5 - jMax)));
        }
        this.A05 = jAbs;
        long j7 = this.A08;
        if (j7 != -9223372036854775807L && AbstractC50863Ofy.A0I(j7) < 1000) {
            return this.A00;
        }
        this.A08 = SystemClock.elapsedRealtime();
        long j8 = jMax + (jAbs * 3);
        long j9 = this.A02;
        float f2 = this.A00 - 1.0f;
        if (j9 <= j8) {
            jMax2 = Math.max(j9, Math.min(j - ((long) (Math.max(0.0f, f2) / 1.0E-7f)), j8));
            this.A02 = jMax2;
            j3 = this.A04;
            if (j3 != -9223372036854775807L && jMax2 > j3) {
            }
            j4 = j - jMax2;
            if (Math.abs(j4) >= 20000) {
                this.A00 = 1.0f;
                return 1.0f;
            }
            float fA01 = AbstractC50864Ofz.A01((1.0E-7f * j4) + 1.0f, this.A01, this.A07);
            this.A00 = fA01;
            return fA01;
        }
        long[] jArr = {j8, this.A03, j9 - (((long) (f2 * 1000000.0f)) + ((long) ((this.A01 - 1.0f) * 1000000.0f)))};
        int i = 1;
        j3 = jArr[0];
        do {
            long j10 = jArr[i];
            if (j10 > j3) {
                j3 = j10;
            }
            i++;
        } while (i < 3);
        this.A02 = j3;
        jMax2 = j3;
        j4 = j - jMax2;
        if (Math.abs(j4) >= 20000) {
        }
    }

    @Override // p000X.InterfaceC132566Lj
    public long BHu() {
        return this.A02;
    }

    @Override // p000X.InterfaceC132566Lj
    public void Bme() {
        long j = this.A02;
        if (j != -9223372036854775807L) {
            long j2 = j + 500000;
            this.A02 = j2;
            long j3 = this.A04;
            if (j3 != -9223372036854775807L && j2 > j3) {
                this.A02 = j3;
            }
            this.A08 = -9223372036854775807L;
        }
    }

    @Override // p000X.InterfaceC132566Lj
    public void D0t(C132516Le c132516Le) {
        this.A09 = Util.A0B(c132516Le.A04);
        this.A0A = Util.A0B(c132516Le.A03);
        this.A04 = Util.A0B(c132516Le.A02);
        float f = c132516Le.A01;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        this.A07 = f;
        float f2 = c132516Le.A00;
        float f3 = f2 != -3.4028235E38f ? f2 : 1.03f;
        this.A01 = f3;
        if (f == 1.0f && f3 == 1.0f) {
            this.A09 = -9223372036854775807L;
        }
        A00();
    }

    @Override // p000X.InterfaceC132566Lj
    public void D5H(long j) {
        this.A0B = j;
        A00();
    }
}
