package p000X;

import android.os.SystemClock;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.errorreporting.lacrima.common.check.DirectReports;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0qH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20650qH implements C0qG {
    public static final Map A0L;
    public int A03;
    public int A04;
    public long A05;
    public C20700qN A06;
    public Boolean A07;
    public Character A08;
    public ScheduledExecutorService A09;
    public ScheduledFuture A0A;
    public boolean A0B;
    public boolean A0C;
    public final C12460a5 A0D;
    public final C20670qJ A0G;
    public final RunnableC23440v6 A0H;
    public final short A0J;
    public int A01 = Integer.MAX_VALUE;
    public int A02 = Integer.MAX_VALUE;
    public int A00 = 0;
    public final C20600qB A0E = new C20600qB(this);
    public final C20610qC A0F = new C20610qC(this);
    public final Runnable A0I = new Runnable() { // from class: X.0qD
        public static final String __redex_internal_original_name = "ApplicationLifecycleEventHistory$3";

        @Override // java.lang.Runnable
        public void run() {
            ScheduledFuture scheduledFuture;
            C20650qH c20650qH = this.A00;
            synchronized (c20650qH) {
                if (c20650qH.A0G != null) {
                    C20650qH.A00(c20650qH);
                    Boolean bool = c20650qH.A07;
                    if (bool != null && !bool.booleanValue() && (scheduledFuture = c20650qH.A0A) != null) {
                        scheduledFuture.cancel(false);
                        c20650qH.A0A = null;
                    }
                }
            }
        }
    };
    public final InterfaceC13780cP A0K = new InterfaceC13780cP() { // from class: X.0qE
        @Override // p000X.InterfaceC13780cP
        public byte Acx(int i) {
            if (i == 2) {
                return (byte) 0;
            }
            throw AbstractC10760Rg.A03("Not a byte field: ", i);
        }

        @Override // p000X.InterfaceC13780cP
        public short BDc(int i) {
            if (i == 1) {
                return this.A00.A0J;
            }
            throw AbstractC10760Rg.A03("Not a short field: ", i);
        }

        @Override // p000X.InterfaceC13780cP
        public int Ats(int i) {
            if (i == 0) {
                return 0;
            }
            throw AbstractC10760Rg.A03("Not an int field: ", i);
        }

        @Override // p000X.InterfaceC13780cP
        public long AxO(int i) {
            throw AnonymousClass001.A0L("No long field");
        }

        @Override // p000X.InterfaceC13780cP
        public int B2k() {
            return 3;
        }

        @Override // p000X.InterfaceC13780cP
        public int BEK(int i) {
            if (i == 0) {
                return 4;
            }
            if (i == 1) {
                return 2;
            }
            if (i == 2) {
                return 1;
            }
            throw new IllegalArgumentException();
        }
    };

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r7v0 X.0qH) */
    public static synchronized void A00(C20650qH c20650qH) {
        synchronized (c20650qH) {
            C20700qN c20700qN = c20650qH.A06;
            if (c20700qN != null) {
                try {
                    long jUptimeMillis = SystemClock.uptimeMillis() - c20650qH.A05;
                    if (jUptimeMillis > 2147483647L) {
                        jUptimeMillis = 2147483647L;
                    }
                    int i = (int) jUptimeMillis;
                    try {
                        if (!c20700qN.A03) {
                            C20700qN.A05(c20700qN);
                        }
                        int i2 = c20700qN.A0B[0];
                        MappedByteBuffer mappedByteBuffer = c20700qN.A08;
                        int iPosition = mappedByteBuffer.position();
                        try {
                            mappedByteBuffer.position(i2);
                            mappedByteBuffer.putInt(i);
                            mappedByteBuffer.position(iPosition);
                        } catch (Throwable th) {
                            mappedByteBuffer.position(iPosition);
                            throw th;
                        }
                    } catch (Exception e) {
                        AbstractC23000uN.A00().C3q("AppLiftcycleUpdateLastTS", e, null);
                        A01(c20650qH, e, "Exception writing timestamp");
                    }
                } catch (Throwable th2) {
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.0qH) */
    public static synchronized void A01(C20650qH c20650qH, Exception exc, String str) {
        synchronized (c20650qH) {
            c20650qH.A03(exc, str, 0, 0);
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r8v0 X.0qH) */
    public static synchronized void A02(C20650qH c20650qH, Integer num, byte... bArr) {
        synchronized (c20650qH) {
            C20700qN c20700qN = c20650qH.A06;
            if (c20700qN != null) {
                if (num != C0RG.A0N) {
                    c20650qH.A08 = null;
                }
                long jUptimeMillis = SystemClock.uptimeMillis() - c20650qH.A05;
                if (jUptimeMillis > 2147483647L) {
                    jUptimeMillis = 2147483647L;
                }
                int i = (int) jUptimeMillis;
                int length = bArr.length;
                byte[] bArr2 = new byte[length + 4];
                C20700qN.A03(i, bArr2, 0);
                System.arraycopy(bArr, 0, bArr2, 4, length);
                try {
                    c20700qN.A0F(num.intValue(), bArr2);
                } catch (Exception e) {
                    AbstractC23000uN.A00().C3q("AppLiftcycleWrite", e, null);
                    c20650qH.A03(e, "Exception writing record", num.intValue(), length);
                    try {
                        c20700qN.A0C();
                    } catch (Exception e2) {
                        AbstractC23000uN.A00().C3q("AppLiftcycleResetBuf", e2, null);
                        A01(c20650qH, e2, "Exception resetting buffer");
                    }
                }
            }
        }
    }

    private synchronized void A03(Exception exc, String str, int i, int i2) {
        C20700qN c20700qN = this.A06;
        if (c20700qN != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Read position: ");
            sbA0k.append(c20700qN.A02);
            sbA0k.append(" cycle counter: ");
            sbA0k.append((int) c20700qN.A00);
            sbA0k.append(" write position: ");
            sbA0k.append(c20700qN.A08.position());
            sbA0k.append(" last record start: ");
            sbA0k.append(c20700qN.A01);
            sbA0k.append(" last cycled: ");
            sbA0k.append(c20700qN.A04);
            sbA0k.append(" record size: ");
            sbA0k.append(i);
            sbA0k.append(" space: ");
            sbA0k.append(i2);
            new StringBuilder();
            synchronized (c20700qN) {
            }
            DirectReports.A02(null, null, null, null, str, sbA0k.toString(), exc);
        }
    }

    public synchronized void A04(Integer num, Object obj) {
        C12460a5 c12460a5 = this.A0D;
        char cA00 = c12460a5 != null ? c12460a5.A00(C12430a1.A02(obj)) : '!';
        Integer num2 = C0RG.A0H;
        byte bA00 = (byte) C0a6.A00(num);
        int iHashCode = obj.hashCode();
        A02(this, num2, (byte) cA00, bA00, (byte) ((iHashCode >>> 24) & 255), (byte) ((iHashCode >>> 16) & 255), (byte) ((iHashCode >>> 8) & 255), (byte) (iHashCode & 255));
    }

    @Override // p000X.C0qG
    public synchronized void C6g(boolean z) {
        short s;
        ScheduledExecutorService scheduledExecutorService;
        if (this.A0B) {
            Boolean bool = this.A07;
            if (bool == null || bool.booleanValue() != z) {
                Integer num = z ? C0RG.A1O : C0RG.A02;
                this.A07 = new Boolean(z);
                AnonymousClass001.A18(this, num);
                if (z && this.A0A == null && (s = this.A0J) > 0 && (scheduledExecutorService = this.A09) != null) {
                    long j = s;
                    this.A0A = scheduledExecutorService.scheduleWithFixedDelay(this.A0I, j, j, TimeUnit.MILLISECONDS);
                }
            } else {
                A00(this);
            }
        }
    }

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        A0L = mapA0w;
        AnonymousClass001.A1E(100, mapA0w, 0);
        AnonymousClass001.A1E(Integer.valueOf(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), mapA0w, 1);
        AnonymousClass001.A1E(130, mapA0w, 2);
        AnonymousClass001.A1E(Integer.valueOf(MapboxConstants.ANIMATION_DURATION_SHORT), mapA0w, 3);
        AnonymousClass001.A1E(200, mapA0w, 4);
        AnonymousClass001.A1E(230, mapA0w, 5);
        AnonymousClass001.A1E(Integer.valueOf(MapboxConstants.ANIMATION_DURATION), mapA0w, 6);
        AnonymousClass001.A1E(325, mapA0w, 7);
        AnonymousClass001.A1E(350, mapA0w, 8);
        AnonymousClass001.A1E(400, mapA0w, 9);
        AnonymousClass001.A1E(500, mapA0w, 10);
        AnonymousClass001.A1E(Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), mapA0w, 11);
    }

    public C20650qH(C12460a5 c12460a5, InterfaceC20660qI interfaceC20660qI, RunnableC23440v6 runnableC23440v6, File file, int i) {
        int i2;
        this.A0H = runnableC23440v6;
        File fileA0F = AnonymousClass001.A0F(file, "hist.bin");
        if (fileA0F.exists()) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0Z("File exists: ", fileA0F.getName()));
        }
        C20670qJ c20670qJAIv = interfaceC20660qI.AIv(fileA0F, 4096);
        this.A0G = c20670qJAIv;
        if (c20670qJAIv != null) {
            Integer[] numArrA00 = C0RG.A00(26);
            int length = numArrA00.length;
            int[] iArr = new int[length - 1];
            for (int i3 = 1; i3 < length; i3++) {
                int i4 = i3 - 1;
                switch (numArrA00[i3].intValue()) {
                    case 1:
                    case 7:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                        i2 = 7;
                        break;
                    case 2:
                    case 4:
                    case 5:
                    case 9:
                    case 10:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 21:
                    case 22:
                        i2 = 5;
                        break;
                    case 3:
                        i2 = 8;
                        break;
                    case 6:
                    case 19:
                    case 20:
                    case 23:
                        i2 = 6;
                        break;
                    case 8:
                    case 25:
                        i2 = 10;
                        break;
                    case 24:
                        i2 = 11;
                        break;
                    default:
                        i2 = 0;
                        break;
                }
                iArr[i4] = i2;
            }
            this.A06 = new C20700qN(this.A0K, this.A0G.A00, iArr, (byte) -7, 4096, false);
        }
        this.A0J = i <= 32767 ? (short) i : Short.MAX_VALUE;
        this.A0D = c12460a5;
        this.A07 = new Boolean(false);
    }
}
