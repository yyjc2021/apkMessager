package p000X;

import com.facebook.proxygen.LigerSamplePolicy;

/* renamed from: X.1cU */
/* loaded from: classes2.dex */
public final class C1cU {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public final C273418w A07 = C273518x.A00(16424);
    public final C273418w A09 = C273518x.A00(65725);
    public final C273418w A0B = C273518x.A00(65750);
    public final C273418w A0A = C273518x.A00(16833);
    public final C273418w A08 = C273318u.A00(68410);

    public static final C0Js A00(C1cU c1cU) {
        return (C0Js) c1cU.A0B.A00.get();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.1cU) */
    public static final synchronized void A01(C1cU c1cU, long j) {
        synchronized (c1cU) {
            if (!A02(c1cU, j)) {
                c1cU.notifyAll();
            }
        }
    }

    public static final boolean A02(C1cU c1cU, long j) {
        if (c1cU.A03 == 0 && j - ((C1GO) c1cU.A09.A00.get()).A0Y < 15000) {
            return true;
        }
        long j2 = c1cU.A00;
        if (j2 > 0 && j2 > c1cU.A03 && j2 - c1cU.A02 > 1000 && j - j2 < 10000) {
            return true;
        }
        long j3 = c1cU.A01;
        return j3 - c1cU.A02 > 1000 && j - j3 < LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT && j3 > c1cU.A03;
    }

    public final long A03(Integer num) {
        C24750yX.A0G(num, 0);
        int iIntValue = num.intValue();
        long j = iIntValue != 1 ? iIntValue != 2 ? this.A06 : this.A05 : this.A04;
        if (j == 0) {
            return 0L;
        }
        return A00(this).now() - j;
    }

    public final synchronized void A04(Integer num) {
        int iA02 = C18P.A02(num);
        if (iA02 == 1) {
            this.A04 = 0L;
        } else if (iA02 != 2) {
            this.A06 = 0L;
        } else {
            this.A05 = 0L;
        }
        this.A03 = A00(this).now();
        ((C57832iR) C273418w.A0D(this.A0A)).A01 = true;
        notifyAll();
    }

    public final synchronized void A05(Integer num) {
        C24750yX.A0G(num, 0);
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            this.A04 = A00(this).now();
        } else if (iIntValue != 2) {
            this.A06 = A00(this).now();
        } else {
            this.A05 = A00(this).now();
        }
        this.A03 = A00(this).now();
        ((C57832iR) this.A0A.A00.get()).A01 = true;
        notifyAll();
    }
}
