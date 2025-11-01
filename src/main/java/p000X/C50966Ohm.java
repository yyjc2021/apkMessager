package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.List;

/* renamed from: X.Ohm */
/* loaded from: classes10.dex */
public final class C50966Ohm {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public C7B3 A05;
    public C7B3 A06;
    public C7B3 A07;
    public long A08;
    public long A09;
    public final C0Js A0A;
    public final C0M4 A0B;
    public final C6G0 A0C;
    public final List A0D = AnonymousClass001.A0t();

    public C50966Ohm(C0Js c0Js, C0M4 c0m4, C6G0 c6g0) {
        this.A0A = c0Js;
        this.A0B = c0m4;
        this.A0C = c6g0;
        A03();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r14v0 X.Ohm) */
    /* JADX WARN: Removed duplicated region for block: B:44:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A00(C50966Ohm c50966Ohm) {
        synchronized (c50966Ohm) {
            long jNow = c50966Ohm.A0A.now();
            long j = c50966Ohm.A03;
            if (j > 0) {
                long j2 = jNow - j;
                if (j2 <= ((C51120OkQ) c50966Ohm.A0B.get()).A01) {
                    j2 = 0;
                }
                if (j2 > 0) {
                    c50966Ohm.A00++;
                    if (j2 > 200) {
                        c50966Ohm.A01++;
                    }
                    c50966Ohm.A04 += j2;
                    C7B3 c7b3 = new C7B3(c50966Ohm.A08, c50966Ohm.A03, j2);
                    if (c50966Ohm.A05 == null) {
                        c50966Ohm.A05 = c7b3;
                    }
                    c50966Ohm.A06 = c7b3;
                    if (c50966Ohm.A07 == null || j2 > (r0.A01 / 1000.0f) * 1000.0f) {
                        c50966Ohm.A07 = c7b3;
                    }
                    c50966Ohm.A0D.add(c7b3);
                }
                long j3 = c50966Ohm.A09;
                if (j3 > 0) {
                    long j4 = j3 - c50966Ohm.A03;
                    if (j4 >= 0) {
                        c50966Ohm.A02 = j4;
                    }
                }
                c50966Ohm.A03 = -1L;
                c50966Ohm.A08 = -1L;
                c50966Ohm.A09 = -1L;
            }
        }
    }

    public final synchronized C51101Ok7 A01() {
        long jNow;
        long j;
        try {
        } catch (IllegalStateException e) {
            C6G0 c6g0 = this.A0C;
            c6g0.A00.softReport("StallTimeCalculation", e);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            C6G0.A01(c6g0, "StallTimeCalculation", message, XplatRemoteAsset.UNKNOWN);
        }
        if (this.A03 >= 0) {
            throw AnonymousClass001.A0P("Must call .end() first");
        }
        jNow = this.A0A.now();
        j = jNow - ((C51120OkQ) this.A0B.get()).A00;
        while (true) {
            List list = this.A0D;
            if (!list.isEmpty()) {
                C7B3 c7b3 = (C7B3) list.get(0);
                if (c7b3.A03 + c7b3.A01 > j) {
                    break;
                }
                list.remove(0);
            } else {
                break;
            }
        }
        return new C51101Ok7(this, jNow, j);
    }

    public final synchronized void A02() {
        if (this.A03 < 0) {
            this.A03 = this.A0A.now();
        }
    }

    public final synchronized void A03() {
        this.A00 = 0;
        this.A01 = 0;
        this.A04 = 0L;
        this.A03 = -1L;
        this.A08 = -1L;
        this.A05 = null;
        this.A06 = null;
        this.A07 = null;
        this.A0D.clear();
        this.A09 = -1L;
        this.A02 = 0L;
    }

    public final synchronized void A04(long j) {
        if (this.A03 < 0) {
            this.A03 = this.A0A.now();
            this.A08 = j;
        }
    }
}
