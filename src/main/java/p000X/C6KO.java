package p000X;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.Surface;
import androidx.media3.common.util.Util;

/* renamed from: X.6KO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6KO {
    public float A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public Surface A07;
    public float A08;
    public float A09;
    public float A0A;
    public long A0B;
    public long A0C;
    public boolean A0D;
    public final C6KP A0E = new C6KP();
    public final InterfaceC163407kP A0F;
    public final C6KS A0G;

    public C6KO(Context context) {
        InterfaceC163407kP c6kr = null;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            DisplayManager displayManager = (DisplayManager) applicationContext.getSystemService("display");
            c6kr = displayManager != null ? new C6KR(displayManager) : R0O.A00(applicationContext);
        }
        this.A0F = c6kr;
        this.A0G = c6kr != null ? C6KS.A05 : null;
        this.A05 = -9223372036854775807L;
        this.A06 = -9223372036854775807L;
        this.A08 = -1.0f;
        this.A00 = 1.0f;
        this.A01 = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00() {
        float f;
        if (Util.A00 < 30 || this.A07 == null) {
            return;
        }
        C6KP c6kp = this.A0E;
        C6KQ c6kq = c6kp.A03;
        boolean zA02 = c6kq.A02();
        if (zA02) {
            f = (float) (1.0E9d / (c6kq.A01 != 0 ? c6kq.A02 / r2 : 0L));
        } else {
            f = this.A08;
        }
        float f2 = this.A09;
        if (f != f2) {
            if (f == -1.0f || f2 == -1.0f) {
                if (f == -1.0f && c6kp.A00 < 30) {
                    return;
                }
            } else if (zA02) {
                float f3 = c6kq.A02 < 5000000000L ? 1.0f : 0.02f;
                if (Math.abs(f - f2) < f3) {
                    return;
                }
            }
            this.A09 = f;
            A02(this, false);
        }
    }

    public static void A01(C6KO c6ko) {
        Surface surface;
        if (Util.A00 < 30 || (surface = c6ko.A07) == null || c6ko.A01 == Integer.MIN_VALUE || c6ko.A0A == 0.0f) {
            return;
        }
        c6ko.A0A = 0.0f;
        AbstractC155907Tc.A00(surface, 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C6KO c6ko, boolean z) {
        Surface surface;
        float f;
        if (Util.A00 < 30 || (surface = c6ko.A07) == null || c6ko.A01 == Integer.MIN_VALUE) {
            return;
        }
        if (c6ko.A0D) {
            float f2 = c6ko.A09;
            f = f2 != -1.0f ? f2 * c6ko.A00 : 0.0f;
        }
        if (z || c6ko.A0A != f) {
            c6ko.A0A = f;
            AbstractC155907Tc.A00(surface, f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A03(long j) {
        long j2;
        long j3;
        if (this.A03 != -1) {
            C6KQ c6kq = this.A0E.A03;
            if (c6kq.A02()) {
                j2 = this.A0B + ((long) (((c6kq.A01 != 0 ? c6kq.A02 / r0 : 0L) * (this.A02 - r6)) / this.A00));
                if (Math.abs(j - j2) > 20000000) {
                    this.A02 = 0L;
                    this.A03 = -1L;
                    this.A04 = -1L;
                    j2 = j;
                }
            } else {
                j2 = j;
            }
        }
        this.A04 = this.A02;
        this.A0C = j2;
        C6KS c6ks = this.A0G;
        if (c6ks != null && this.A05 != -9223372036854775807L) {
            long j4 = c6ks.A04;
            if (j4 != -9223372036854775807L) {
                long j5 = this.A05;
                long j6 = j4 + (((j2 - j4) / j5) * j5);
                if (j2 <= j6) {
                    j3 = j6 - j5;
                } else {
                    j3 = j6;
                    j6 = j5 + j6;
                }
                if (j6 - j2 >= j2 - j3) {
                    j6 = j3;
                }
                return j6 - this.A06;
            }
        }
        return j2;
    }

    public void A04() {
        this.A0D = true;
        this.A02 = 0L;
        this.A03 = -1L;
        this.A04 = -1L;
        InterfaceC163407kP interfaceC163407kP = this.A0F;
        if (interfaceC163407kP != null) {
            C6KS c6ks = this.A0G;
            AbstractC116205dI.A01(c6ks);
            c6ks.A02.sendEmptyMessage(1);
            interfaceC163407kP.Cm2(new InterfaceC161837hl() { // from class: X.R0N
                @Override // p000X.InterfaceC161837hl
                public final void Bze(Display display) {
                    long j;
                    C6KO c6ko = this.A00;
                    if (display != null) {
                        long refreshRate = (long) (1.0E9d / display.getRefreshRate());
                        c6ko.A05 = refreshRate;
                        j = (refreshRate * 80) / 100;
                    } else {
                        AbstractC116545dq.A04(AbstractC93724aA.A00(908), "Unable to query display refresh rate");
                        j = -9223372036854775807L;
                        c6ko.A05 = -9223372036854775807L;
                    }
                    c6ko.A06 = j;
                }
            });
        }
        A02(this, false);
    }

    public void A05() {
        this.A0D = false;
        InterfaceC163407kP interfaceC163407kP = this.A0F;
        if (interfaceC163407kP != null) {
            interfaceC163407kP.DGl();
            C6KS c6ks = this.A0G;
            AbstractC116205dI.A01(c6ks);
            c6ks.A02.sendEmptyMessage(2);
        }
        A01(this);
    }

    public void A06(float f) {
        this.A08 = f;
        C6KP c6kp = this.A0E;
        c6kp.A03.A00();
        c6kp.A02.A00();
        c6kp.A04 = false;
        c6kp.A01 = -9223372036854775807L;
        c6kp.A00 = 0;
        A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(long j) {
        long j2 = this.A04;
        if (j2 != -1) {
            this.A03 = j2;
            this.A0B = this.A0C;
        }
        this.A02++;
        C6KP c6kp = this.A0E;
        long j3 = j * 1000;
        C6KQ c6kq = c6kp.A03;
        c6kq.A01(j3);
        if (c6kq.A02()) {
            c6kp.A04 = false;
        } else if (c6kp.A01 != -9223372036854775807L) {
            if (c6kp.A04) {
                C6KQ c6kq2 = c6kp.A02;
                long j4 = c6kq2.A00;
                if (j4 != 0 && c6kq2.A07[(int) ((j4 - 1) % 15)]) {
                    c6kp.A02.A00();
                    c6kq2 = c6kp.A02;
                    c6kq2.A01(c6kp.A01);
                }
                c6kp.A04 = true;
                c6kq2.A01(j3);
            }
        }
        if (c6kp.A04) {
            C6KQ c6kq3 = c6kp.A02;
            if (c6kq3.A02()) {
                C6KQ c6kq4 = c6kp.A03;
                c6kp.A03 = c6kq3;
                c6kp.A02 = c6kq4;
                c6kp.A04 = false;
            }
        }
        c6kp.A01 = j3;
        c6kp.A00 = c6kp.A03.A02() ? 0 : c6kp.A00 + 1;
        A00();
    }
}
