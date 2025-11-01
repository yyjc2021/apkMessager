package p000X;

import android.os.SystemClock;
import androidx.media3.common.util.Util;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.6L7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6L7 implements InterfaceC164887mv {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public long A05;
    public long A06;
    public Integer A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public final int A0E;
    public final long A0F;
    public final C6L5 A0G;
    public final C6L3 A0H;
    public final C115825ca A0I;
    public final C115755cT A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final int A0R;
    public final long A0S;
    public final C115835cb A0T;
    public final C115685cJ A0U;
    public final AtomicBoolean A0V;
    public final AtomicBoolean A0W;
    public final boolean A0X;
    public long A07 = -9223372036854775807L;
    public volatile long A0Y = -9223372036854775807L;
    public volatile long A0Z = -9223372036854775807L;
    public long A08 = -1;
    public long A04 = -9223372036854775807L;

    public C6L7(C6L5 c6l5, C115835cb c115835cb, C6L3 c6l3, C115685cJ c115685cJ, C115825ca c115825ca, C115755cT c115755cT, Integer num, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        boolean z12 = i >= 0;
        String strA0k = AbstractC10760Rg.A0k("mBufferForPlaybackMs", " cannot be less than ", ConstantsKt.CAMERA_ID_FRONT);
        if (z12) {
            z12 = i2 >= 0;
            strA0k = AbstractC10760Rg.A0k("mBufferForPlaybackAfterRebufferMs", " cannot be less than ", ConstantsKt.CAMERA_ID_FRONT);
            if (z12) {
                this.A0G = c6l5;
                this.A06 = i * 1000;
                this.A00 = 1.0f;
                this.A05 = i2 * 1000;
                this.A0J = c115755cT;
                this.A0R = i3;
                this.A03 = i4;
                this.A01 = i5;
                this.A0D = z;
                this.A0M = z2;
                this.A0P = z3;
                this.A0H = c6l3;
                this.A0I = c115825ca;
                this.A0T = c115835cb;
                this.A0U = c115685cJ;
                this.A0W = atomicBoolean;
                this.A0V = atomicBoolean2;
                this.A0X = z4;
                this.A0B = z5;
                this.A09 = num;
                this.A0C = z6;
                this.A0N = z7;
                this.A0L = z8;
                this.A0Q = z9;
                this.A0E = i6;
                this.A0K = z10;
                this.A0O = z11;
                this.A0F = j;
                this.A0S = j2;
                return;
            }
        }
        AbstractC116205dI.A07(z12, strA0k);
        throw C0RU.createAndThrow();
    }

    private long A00() {
        C115755cT c115755cT;
        int i;
        long j = this.A0Y;
        long j2 = this.A0Z;
        if (j == -9223372036854775807L) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j3 = this.A07;
            if (j3 == -9223372036854775807L) {
                this.A07 = jElapsedRealtime;
            } else if (jElapsedRealtime - j3 > j2) {
                this.A0Y = -9223372036854775807L;
                this.A07 = -9223372036854775807L;
            }
        }
        long j4 = this.A0Y;
        if (j4 != -9223372036854775807L) {
            UUID uuid = AbstractC51151Ol2.A04;
            return Util.A0B(j4);
        }
        if (!this.A0C || (c115755cT = this.A0J) == null) {
            return this.A05;
        }
        if (this.A0B) {
            i = 5;
            if (C0RG.A00.equals(C0RG.A01)) {
                i = 4;
            }
        } else {
            int iIntValue = this.A09.intValue();
            if (iIntValue != 0) {
                i = 17;
                if (iIntValue != 1) {
                    i = 3;
                }
            } else {
                i = 7;
            }
        }
        return C115755cT.A01(c115755cT, i) * 1000;
    }

    private void A01(boolean z) {
        this.A02 = 0;
        this.A0A = false;
        if (z) {
            this.A0G.A00();
        }
        this.A0Y = -9223372036854775807L;
        this.A07 = -9223372036854775807L;
        this.A08 = -1L;
        this.A04 = -9223372036854775807L;
    }

    private boolean A02() {
        AtomicBoolean atomicBoolean;
        return (this.A0X && (atomicBoolean = this.A0V) != null && atomicBoolean.get()) || this.A0W.get();
    }

    @Override // p000X.InterfaceC164887mv
    public InterfaceC163387kN AYe() {
        return this.A0G;
    }

    @Override // p000X.InterfaceC164887mv
    public long Aan(C6M5 c6m5) {
        return 0L;
    }

    @Override // p000X.InterfaceC164887mv
    public void CLz(C6M5 c6m5) {
        A01(false);
    }

    @Override // p000X.InterfaceC164887mv
    public void COu(C6M5 c6m5) {
        A01(true);
    }

    @Override // p000X.InterfaceC164887mv
    public void CX7(C6M5 c6m5) {
        A01(true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC164887mv
    public void Cb8(C6O7 c6o7, C6M2 c6m2, InterfaceC132646Lr[] interfaceC132646LrArr) {
        int i = this.A0R;
        if (i == -1) {
            i = 0;
            for (InterfaceC132646Lr interfaceC132646Lr : interfaceC132646LrArr) {
                if (interfaceC132646Lr != null) {
                    int i2 = interfaceC132646Lr.BKd().A02;
                    int i3 = 0;
                    int i4 = 131072;
                    if (!this.A0D) {
                        switch (i2) {
                            case -1:
                                throw new IllegalArgumentException();
                            case 1:
                                i4 = 3538944;
                                break;
                            case 2:
                                i4 = 13107200;
                                break;
                        }
                    } else {
                        if (i2 == 1) {
                            i3 = this.A01;
                        } else if (i2 == 2) {
                            i3 = this.A03;
                        } else if (i2 == 3 || i2 == 5) {
                        }
                        i += i3;
                    }
                    i3 = i4;
                    i += i3;
                }
            }
        }
        this.A02 = i;
        this.A0G.A01(i);
    }

    @Override // p000X.InterfaceC164887mv
    public boolean Csf(C6M5 c6m5) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0169 A[Catch: all -> 0x01f5, TryCatch #0 {all -> 0x01f5, blocks: (B:3:0x000c, B:5:0x001b, B:7:0x0023, B:13:0x002d, B:15:0x0031, B:17:0x0039, B:21:0x0046, B:24:0x0056, B:26:0x005c, B:29:0x0064, B:31:0x0069, B:35:0x0073, B:57:0x00ac, B:61:0x00b6, B:65:0x00c0, B:71:0x00d1, B:73:0x00d5, B:75:0x00d9, B:77:0x00df, B:79:0x00ed, B:120:0x016d, B:123:0x0175, B:124:0x017f, B:126:0x0183, B:129:0x0192, B:134:0x019a, B:141:0x01aa, B:144:0x01b0, B:145:0x01b1, B:146:0x01b2, B:148:0x01ba, B:150:0x01be, B:152:0x01c4, B:155:0x01ca, B:157:0x01d0, B:159:0x01db, B:160:0x01e3, B:163:0x01f1, B:140:0x01a8, B:139:0x01a4, B:68:0x00c7, B:70:0x00cf, B:81:0x00f4, B:85:0x00fd, B:89:0x0107, B:92:0x010d, B:94:0x0111, B:98:0x0119, B:100:0x011d, B:102:0x0121, B:104:0x0125, B:106:0x0135, B:107:0x0137, B:108:0x014b, B:110:0x014f, B:112:0x0155, B:113:0x0157, B:115:0x015f, B:111:0x0152, B:119:0x0169, B:38:0x007a, B:40:0x0082, B:42:0x0087, B:46:0x0090, B:50:0x009a, B:53:0x00a0, B:55:0x00a8), top: B:167:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0046 A[Catch: all -> 0x01f5, TRY_ENTER, TryCatch #0 {all -> 0x01f5, blocks: (B:3:0x000c, B:5:0x001b, B:7:0x0023, B:13:0x002d, B:15:0x0031, B:17:0x0039, B:21:0x0046, B:24:0x0056, B:26:0x005c, B:29:0x0064, B:31:0x0069, B:35:0x0073, B:57:0x00ac, B:61:0x00b6, B:65:0x00c0, B:71:0x00d1, B:73:0x00d5, B:75:0x00d9, B:77:0x00df, B:79:0x00ed, B:120:0x016d, B:123:0x0175, B:124:0x017f, B:126:0x0183, B:129:0x0192, B:134:0x019a, B:141:0x01aa, B:144:0x01b0, B:145:0x01b1, B:146:0x01b2, B:148:0x01ba, B:150:0x01be, B:152:0x01c4, B:155:0x01ca, B:157:0x01d0, B:159:0x01db, B:160:0x01e3, B:163:0x01f1, B:140:0x01a8, B:139:0x01a4, B:68:0x00c7, B:70:0x00cf, B:81:0x00f4, B:85:0x00fd, B:89:0x0107, B:92:0x010d, B:94:0x0111, B:98:0x0119, B:100:0x011d, B:102:0x0121, B:104:0x0125, B:106:0x0135, B:107:0x0137, B:108:0x014b, B:110:0x014f, B:112:0x0155, B:113:0x0157, B:115:0x015f, B:111:0x0152, B:119:0x0169, B:38:0x007a, B:40:0x0082, B:42:0x0087, B:46:0x0090, B:50:0x009a, B:53:0x00a0, B:55:0x00a8), top: B:167:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007a A[Catch: all -> 0x01f5, TryCatch #0 {all -> 0x01f5, blocks: (B:3:0x000c, B:5:0x001b, B:7:0x0023, B:13:0x002d, B:15:0x0031, B:17:0x0039, B:21:0x0046, B:24:0x0056, B:26:0x005c, B:29:0x0064, B:31:0x0069, B:35:0x0073, B:57:0x00ac, B:61:0x00b6, B:65:0x00c0, B:71:0x00d1, B:73:0x00d5, B:75:0x00d9, B:77:0x00df, B:79:0x00ed, B:120:0x016d, B:123:0x0175, B:124:0x017f, B:126:0x0183, B:129:0x0192, B:134:0x019a, B:141:0x01aa, B:144:0x01b0, B:145:0x01b1, B:146:0x01b2, B:148:0x01ba, B:150:0x01be, B:152:0x01c4, B:155:0x01ca, B:157:0x01d0, B:159:0x01db, B:160:0x01e3, B:163:0x01f1, B:140:0x01a8, B:139:0x01a4, B:68:0x00c7, B:70:0x00cf, B:81:0x00f4, B:85:0x00fd, B:89:0x0107, B:92:0x010d, B:94:0x0111, B:98:0x0119, B:100:0x011d, B:102:0x0121, B:104:0x0125, B:106:0x0135, B:107:0x0137, B:108:0x014b, B:110:0x014f, B:112:0x0155, B:113:0x0157, B:115:0x015f, B:111:0x0152, B:119:0x0169, B:38:0x007a, B:40:0x0082, B:42:0x0087, B:46:0x0090, B:50:0x009a, B:53:0x00a0, B:55:0x00a8), top: B:167:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7 A[Catch: all -> 0x01f5, TryCatch #0 {all -> 0x01f5, blocks: (B:3:0x000c, B:5:0x001b, B:7:0x0023, B:13:0x002d, B:15:0x0031, B:17:0x0039, B:21:0x0046, B:24:0x0056, B:26:0x005c, B:29:0x0064, B:31:0x0069, B:35:0x0073, B:57:0x00ac, B:61:0x00b6, B:65:0x00c0, B:71:0x00d1, B:73:0x00d5, B:75:0x00d9, B:77:0x00df, B:79:0x00ed, B:120:0x016d, B:123:0x0175, B:124:0x017f, B:126:0x0183, B:129:0x0192, B:134:0x019a, B:141:0x01aa, B:144:0x01b0, B:145:0x01b1, B:146:0x01b2, B:148:0x01ba, B:150:0x01be, B:152:0x01c4, B:155:0x01ca, B:157:0x01d0, B:159:0x01db, B:160:0x01e3, B:163:0x01f1, B:140:0x01a8, B:139:0x01a4, B:68:0x00c7, B:70:0x00cf, B:81:0x00f4, B:85:0x00fd, B:89:0x0107, B:92:0x010d, B:94:0x0111, B:98:0x0119, B:100:0x011d, B:102:0x0121, B:104:0x0125, B:106:0x0135, B:107:0x0137, B:108:0x014b, B:110:0x014f, B:112:0x0155, B:113:0x0157, B:115:0x015f, B:111:0x0152, B:119:0x0169, B:38:0x007a, B:40:0x0082, B:42:0x0087, B:46:0x0090, B:50:0x009a, B:53:0x00a0, B:55:0x00a8), top: B:167:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fb  */
    @Override // p000X.InterfaceC164887mv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D7a(C6O7 c6o7) {
        int i;
        boolean z;
        long j = c6o7.A03;
        long j2 = c6o7.A01;
        float f = c6o7.A00;
        boolean z2 = c6o7.A08;
        try {
            AbstractC115865ce.A01("shouldContinueLoading");
            boolean z3 = false;
            if (!A02() && this.A08 < 0 && this.A0P && !z2) {
                z3 = true;
            }
            boolean z4 = false;
            if (!z3) {
                if (this.A0O) {
                    long j3 = this.A0F;
                    if (j3 <= 0 || j + j2 <= j3 * 1000) {
                        C6L5 c6l5 = this.A0G;
                        boolean z5 = c6l5.BKO() >= this.A02;
                        C6L3 c6l3 = this.A0H;
                        C115825ca c115825ca = this.A0I;
                        if (c115825ca != null) {
                            boolean z6 = c115825ca.A02();
                            long j4 = j;
                            boolean z7 = c6l3.A0A;
                            if (z7 ? C6L3.A01(c6l3) : false) {
                                long jA00 = c6l3.A03;
                                if (jA00 <= 0) {
                                    if (c6l3.A08.get()) {
                                        jA00 = c6l3.A02;
                                    } else if (!z2) {
                                        jA00 = c6l3.A04;
                                        if (jA00 <= 0) {
                                            if (z7 && C6L3.A01(c6l3) && j > 0 && c6l3.A0B) {
                                                j4 = 0;
                                            }
                                            jA00 = C6L3.A00(c6l3, j4, z6);
                                            if (jA00 <= 0) {
                                                jA00 = c6l3.A01;
                                            }
                                        }
                                    }
                                }
                                if (c115825ca != null) {
                                    boolean z8 = c115825ca.A02();
                                    if (z7 ? C6L3.A01(c6l3) : false) {
                                        long jMin = c6l3.A03;
                                        if (jMin <= 0) {
                                            if (c6l3.A08.get()) {
                                                jMin = c6l3.A02;
                                            } else if (!z2) {
                                                jMin = c6l3.A04;
                                                if (jMin <= 0) {
                                                    if (z7 && C6L3.A01(c6l3) && j > 0 && c6l3.A0B) {
                                                        j = 0;
                                                    }
                                                    C115295bc c115295bc = c6l3.A06;
                                                    if (c115295bc == null || c6l3.A09) {
                                                        jMin = c6l3.A00;
                                                    } else {
                                                        if (z8) {
                                                            i = c115295bc.wifiHighWaterMarkDeltaMs;
                                                        } else {
                                                            C115755cT c115755cT = c6l3.A05;
                                                            if (c115755cT != null && c115755cT.A02 && c115295bc.enableTuningOnCellExcellent) {
                                                                int i2 = c115295bc.cellExcellentMinHighWaterMarkMs;
                                                                int i3 = c115295bc.cellExcellentMaxHighWaterMarkMs;
                                                                float f2 = c115295bc.cellExcellentHighWaterMarkMultiplier;
                                                                float f3 = 1.0f;
                                                                Integer num = c6l3.A07;
                                                                if (num == C0RG.A01) {
                                                                    f3 = c115295bc.waterMarkLowMultiplier;
                                                                } else if (num == C0RG.A0C) {
                                                                    f3 = c115295bc.waterMarkHighMultiplier;
                                                                }
                                                                jMin = (long) (f3 * Math.min((i2 * 1000) + (f2 * j), i3 * 1000));
                                                                if (jMin <= 0) {
                                                                }
                                                            } else {
                                                                i = c115295bc.cellHighWaterMarkDeltaMs;
                                                            }
                                                        }
                                                        long jA002 = C6L3.A00(c6l3, j, z8);
                                                        if (jA002 != 0) {
                                                            jMin = jA002 + (i * 1000);
                                                            if (jMin <= 0) {
                                                            }
                                                        }
                                                        jMin = c6l3.A00;
                                                    }
                                                }
                                            }
                                        }
                                        if (this.A0L && (!this.A0K || !A02())) {
                                            long j5 = jMin - jA00;
                                            jA00 = Math.max(A00(), jA00);
                                            jMin = this.A0Q ? Math.max(jA00, jMin) : jA00 + j5;
                                        }
                                        if (f > 1.0f) {
                                            jA00 = Math.min(Util.A08(f, jA00), jMin);
                                        }
                                        int i4 = this.A0E;
                                        if (i4 > 0) {
                                            long j6 = i4 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                            jA00 = Math.min(jA00, j6);
                                            jMin = Math.min(jMin, j6);
                                        }
                                        if (j2 < jA00) {
                                            if (!this.A0M) {
                                                z = z5 ? false : true;
                                                this.A0A = z;
                                            }
                                        } else if (j2 > jMin || z5) {
                                            this.A0A = false;
                                            z = false;
                                        } else {
                                            z = this.A0A;
                                        }
                                        if (this.A0N && !z) {
                                            synchronized (c6l5) {
                                            }
                                        }
                                        if (this.A08 < 0 || !this.A0A || A02() || this.A0B || z2) {
                                            z4 = this.A0A;
                                        } else {
                                            long j7 = this.A08;
                                            if (j7 > 0) {
                                                long jA0C = this.A04;
                                                if (jA0C == -9223372036854775807L) {
                                                    UUID uuid = AbstractC51151Ol2.A04;
                                                    jA0C = Util.A0C(j2);
                                                    this.A04 = jA0C;
                                                }
                                                UUID uuid2 = AbstractC51151Ol2.A04;
                                                if (Util.A0C(j2) - jA0C < j7) {
                                                    z4 = true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return z4;
        } finally {
            AbstractC115865ce.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // p000X.InterfaceC164887mv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D8u(C6O7 c6o7) {
        boolean z;
        long jA01;
        long j;
        C115755cT c115755cT;
        int i;
        long j2 = this.A0S;
        if (j2 > 0) {
            long j3 = c6o7.A02;
            if (j3 > 0) {
                z = SystemClock.elapsedRealtime() - j3 < j2;
            }
        }
        long j4 = c6o7.A01;
        float f = c6o7.A00;
        boolean z2 = c6o7.A09;
        long jA09 = Util.A09(f, j4);
        if (z2) {
            j = z ? C115755cT.A01(this.A0J, 9) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE : A00();
        } else {
            if (!this.A0C || (c115755cT = this.A0J) == null) {
                jA01 = this.A06;
            } else {
                if (this.A0B) {
                    Object obj = C0RG.A00;
                    i = 5;
                    if (obj.equals(obj)) {
                        i = 4;
                    }
                } else {
                    int iIntValue = this.A09.intValue();
                    if (iIntValue != 0) {
                        i = 16;
                        if (iIntValue != 1) {
                            i = 2;
                        }
                    } else {
                        i = 6;
                    }
                }
                jA01 = C115755cT.A01(c115755cT, i) * 1000;
            }
            j = (long) (jA01 * this.A00);
        }
        if (j > 0 && jA09 < j && (this.A0M || this.A0G.BKO() < this.A02)) {
            return false;
        }
        this.A0Y = -9223372036854775807L;
        this.A07 = -9223372036854775807L;
        this.A08 = -1L;
        this.A04 = -9223372036854775807L;
        return true;
    }
}
